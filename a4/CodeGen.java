import java.io.*;
import java.util.*;

public class CodeGen {
    private static final Set<String> IRLabels = new HashSet<>();
    private static int labelCounter = 0;

    static class IRFunction {
        String name;
        String retType;
        List<String> params;
        Map<String, String> temps;
        List<String> body;
        List<Integer> lines;

        IRFunction(String name, String retType, List<String> params, Map<String, String> temps, List<String> body, List<Integer> lines) {
            this.name = name;
            this.retType = retType;
            this.params = params;
            this.temps = temps;
            this.body = body;
            this.lines = lines;
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: java CodeGen <input.ir> <output.j>");
            return;
        }

        String inputFile = args[0];
        String outputFile = args[1];

        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

        String programName = "Program";
        List<IRFunction> functions = new ArrayList<>();

        String line;
        String funcName = null, retType = null;
        List<String> paramTypes = new ArrayList<>();
        Map<String, String> tempTypes = new LinkedHashMap<>();
        List<String> body = new ArrayList<>();
        List<Integer> lines = new ArrayList<>();
        int lineNumber = 0;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            lineNumber++;
            if (line.startsWith("PROG")) {
                programName = line.split(" ")[1];
            } else if (line.startsWith("FUNC")) {
                if (funcName != null) {
                    functions.add(new IRFunction(funcName, retType, paramTypes, tempTypes, body, lines));
                }
                funcName = null;
                retType = null;
                paramTypes = new ArrayList<>();
                tempTypes = new LinkedHashMap<>();
                body = new ArrayList<>();
                lines = new ArrayList<>();

                int start = line.indexOf(" ") + 1;
                int paren = line.indexOf('(');
                int endParen = line.indexOf(')');
                funcName = line.substring(start, paren);
                retType = line.substring(endParen + 1);
                String params = line.substring(paren + 1, endParen);
                if (!params.isEmpty()) paramTypes = Arrays.asList(params.split(","));
            } else if (line.startsWith("TEMP")) {
                String[] parts = line.split("[:;]");
                String tempId = "T" + parts[0].split(" ")[1];
                String type = parts[1];
                tempTypes.put(tempId, type);
            } else if (!line.equals("{") && !line.equals("}")) {
                body.add(line);
                lines.add(lineNumber);
                if (line.endsWith(":;")) IRLabels.add(line.replace(":;", ""));
            }
        }
        if (funcName != null) {
            functions.add(new IRFunction(funcName, retType, paramTypes, tempTypes, body, lines));
        }

        writer.write(".source " + inputFile + "\n");
        writer.write(".class public " + programName + "\n");
        writer.write(".super java/lang/Object\n\n");

        for (IRFunction f : functions) {
            emitFunction(writer, f.name, f.retType, f.params, f.temps, f.body, f.lines, programName);
        }

        writer.write(".method public static main([Ljava/lang/String;)V\n");
        writer.write(".limit locals 1\n.limit stack 4\n");
        writer.write("invokestatic " + programName + "/__main()V\nreturn\n.end method\n\n");

        writer.write(".method public <init>()V\n");
        writer.write("aload_0\ninvokenonvirtual java/lang/Object/<init>()V\nreturn\n.end method\n");

        reader.close();
        writer.close();
    }

    private static void emitFunction(BufferedWriter writer, String name, String retType, List<String> params, Map<String, String> temps, List<String> body, List<Integer> lines, String programName) throws IOException {
        String jasminType = jasminType(retType);
        String paramSig = params.stream().map(CodeGen::jasminType).reduce("", String::concat);
        String labelStart = "L_" + labelCounter++;
        String labelEnd = "L_" + labelCounter++;

        writer.write(".method public static " + (name.equals("main") ? "__main" : name) + "(" + paramSig + ")" + jasminType + "\n");
        writer.write(".limit locals " + temps.size() + "\n");

        for (int i = 0; i < temps.size(); i++) {
            writer.write(String.format(".var %d is T%d %s from %s to %s\n", i, i, jasminType(getTempType(i, temps)), labelStart, labelEnd));
        }

        writer.write(".limit stack 16\n");

        writer.write(labelStart + ":\n");
        for (int i = 1; i < temps.size(); i++) {
            writer.write("ldc 0\nistore " + i + "\n");
        }

        for (int i = 0; i < body.size(); i++) {
            writer.write(".line " + lines.get(i) + "\n; " + body.get(i) + "\n");
            if (body.get(i).endsWith(":;")) {
                writer.write(body.get(i).replace(":;", ":") + "\n");
            } else {
                emitInstruction(writer, body.get(i), programName);
            }
        }

        if ("V".equals(retType)) writer.write("return\n");
        writer.write(labelEnd + ":\n.end method\n\n");
    }

    private static void emitInstruction(BufferedWriter writer, String instr, String programName) throws IOException {
        instr = instr.replace(";", "");
        if (instr.startsWith("T")) {
            if (instr.contains("CALL")) {
                String[] parts = instr.split(" := CALL ");
                String dest = parts[0];
                String call = parts[1];
                String func = call.substring(0, call.indexOf('('));
                String args = call.substring(call.indexOf('(') + 1, call.length() - 1);
                for (String arg : args.split(",")) {
                    if (!arg.isEmpty()) writer.write("iload " + tempIndex(arg.trim()) + "\n");
                }
                writer.write("invokestatic " + programName + "/" + func + "(I)I\n");
                writer.write("istore " + tempIndex(dest) + "\n");
            } else if (instr.contains("I==") || instr.contains("I-") || instr.contains("I*")) {
                emitBinary(writer, instr);
            } else if (instr.contains(" := ")) {
                String[] parts = instr.split(" := ");
                String dest = parts[0];
                String value = parts[1];
                if (value.matches("\\d+")) {
                    writer.write("ldc " + value + "\n");
                    writer.write("istore " + tempIndex(dest) + "\n");
                } else if (value.startsWith("\"")) {
                    writer.write("ldc " + value + "\n");
                    writer.write("astore " + tempIndex(dest) + "\n");
                }
            }
        } else if (instr.startsWith("IF ")) {
            String[] parts = instr.split(" ");
            writer.write("iload " + tempIndex(parts[1]) + "\nifne " + parts[3] + "\n");
        } else if (instr.startsWith("IFZ ")) {
            String[] parts = instr.split(" ");
            writer.write("iload " + tempIndex(parts[1]) + "\nifeq " + parts[3] + "\n");
        } else if (instr.startsWith("GOTO ")) {
            writer.write("goto " + instr.split(" ")[1] + "\n");
        } else if (instr.startsWith("RETURN")) {
            if (instr.equals("RETURN")) writer.write("return\n");
            else {
                String temp = instr.split(" ")[1];
                writer.write("iload " + tempIndex(temp) + "\nireturn\n");
            }
        } else if (instr.startsWith("PRINTU ")) {
            String temp = instr.split(" ")[1];
            writer.write("getstatic java/lang/System/out Ljava/io/PrintStream;\n");
            writer.write("aload " + tempIndex(temp) + "\n");
            writer.write("invokevirtual java/io/PrintStream/print(Ljava/lang/String;)V\n");
        } else if (instr.startsWith("PRINTLNI ")) {
            String temp = instr.split(" ")[1];
            writer.write("getstatic java/lang/System/out Ljava/io/PrintStream;\n");
            writer.write("iload " + tempIndex(temp) + "\n");
            writer.write("invokevirtual java/io/PrintStream/println(I)V\n");
        }
    }

    private static void emitBinary(BufferedWriter writer, String instr) throws IOException {
        String[] parts = instr.split(" := ");
        String dest = parts[0];
        String expr = parts[1];
        String[] ops = expr.split(" ");
        String left = ops[0];
        String op = ops[1];
        String right = ops[2];

        writer.write("iload " + tempIndex(left) + "\n");
        writer.write("iload " + tempIndex(right) + "\n");

        switch (op) {
            case "I==" -> {
                String labelTrue = "L_true_" + dest;
                String labelEnd = "L_end_" + dest;
                writer.write("isub\nifeq " + labelTrue + "\nldc 0\ngoto " + labelEnd + "\n");
                writer.write(labelTrue + ":\nldc 1\n" + labelEnd + ":\n");
            }
            case "I-" -> writer.write("isub\n");
            case "I*" -> writer.write("imul\n");
        }
        writer.write("istore " + tempIndex(dest) + "\n");
    }

    private static int tempIndex(String temp) {
        return Integer.parseInt(temp.substring(1));
    }

    private static String jasminType(String type) {
        return switch (type) {
            case "I" -> "I";
            case "F" -> "F";
            case "Z" -> "Z";
            case "U" -> "Ljava/lang/String;";
            case "V" -> "V";
            default -> "I";
        };
    }

    private static String getTempType(int index, Map<String, String> tempTypes) {
        return tempTypes.getOrDefault("T" + index, "I");
    }
}

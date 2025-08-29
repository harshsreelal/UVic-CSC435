import java.util.List;

public class Symbol {
    public String name;
    public String type;
    public boolean isFunction;
    public List<String> argTypes;

    public Symbol(String name, String type, boolean isFunction, List<String> argTypes) {
        this.name = name;
        this.type = type;
        this.isFunction = isFunction;
        this.argTypes = argTypes;
    }

    @Override
    public String toString() {
        return (isFunction ? "function" : "variable") + " " + type + " " + name;
    }
}
#### Build Instructions

* After compiling the CodeGen.java file with "javac CodeGen.java", you run "java CodeGen <input_name.ir> <output_name.j>"
* Once you have the <output_name.j> file, you run "java -jar jasmin.jar <output_name.j>"
* This will generate the respective class file and then it can be run by using "java <class_name.class>"
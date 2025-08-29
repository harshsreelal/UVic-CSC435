#### LLM


After reading the reading through the Ceelish-IR PDF a couple times, I was able to extract the information as to what required to complete the assignment successfully. I realized that I need to focus on implementing temporaries, instruction formats for certain grammar rules according to what was given in the PDF, and type encoding. Although there were some parts of the PDF I did not understand, ChatGPT was able to help me out with that, mostly regarding the grammar rules presented.<br>

I had initially gone the route of updating the ASTNode.java file and implementing a generateIR() method to each subclass, however there was an issue I encountered regarding NullPointerException. Since I could not figure out what the root issue was, after a lot of trial and error, I decided to restart and go with the idea of implementing an IRVisitor.java file, similar to MakeASTVisitor.java. To help manage the temporaries, I had also implemented TempManager.java to keep a list of all the active temporaries. <br>
On top of this, I used to ChatGPT to help:
* come up with some test cases for IR Production
* with bug fixes in IR generation; however could not figure out how to fix bug where it returns null occasionally
* with implementing code in TempManager.java to print the TEMP initializations at the correct position


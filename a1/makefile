# Rough-and-ready makefile for UVic CSC 435, 2025 Summer, A#1

# See assumptions regarding CLASSPATH, version of Java, etc.
# in PrettyPrinter.java comments.
#

GRAMMAR_NAME=Ceelish
GRAMMAR_SRC=$(GRAMMAR_NAME).g4

all: grammar compiler prettyprinter

grammar: $(GRAMMAR_SRC)
	java org.antlr.v4.Tool -visitor -no-listener $(GRAMMAR_SRC)

prettyprinter:
	javac Ceelish*.java   # Very lazy, perhaps a bit too lazy.
	javac *.java   # Very lazy, perhaps a bit too lazy.

compiler:
	javac Ceelish*.java   # Very lazy, perhaps a bit too lazy.
	javac *.java   # Very lazy ... see? Feel free to improve...

clean:
	\rm -f *.class $(GRAMMAR_NAME)*.java $(GRAMMAR_NAME)*.tokens
	\rm -f $(GRAMMAR_NAME)*.lexer $(GRAMMAR_NAME)*.interp

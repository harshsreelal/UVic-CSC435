grammar Ceelish;

program         : function+ ;                               

function        : functionDec1 functionBody ;

functionDec1    : compoundType ID '(' formalParameters? ')' ;

formalParameters
                : compoundType ID moreFormals* ;

moreFormals     : ',' compoundType ID ;

functionBody    : '{' varDec1* statement* '}' ;

varDec1         : compoundType ID ';' ;

compoundType    : type ('[' INTEGER_CONSTANT ']')? ;

type            : 'int'
                | 'float'
                | 'char'
                | 'string'
                | 'boolean'
                | 'void' 
                ;

statement       : ';'                                       #StatementEmpty
                | expr ';'                                  #StatementExpr
                | 'if' '(' expr ')' block                   #StatementIf
                | 'if' '(' expr ')' block 'else' block      #StatementIfElse
                | 'while' '(' expr ')' block                #StatementWhile
                | 'print' expr ';'                          #StatementPrint
                | 'println' expr ';'                        #StatementPrintln
                | 'return' expr? ';'                        #StatementReturn
                | ID '=' expr ';'                           #StatementAssign
                | ID '[' expr ']' '=' expr ';'              #StatementArrayAssign
                ;

block           : '{' statement* '}'                        #FunctionBlock;

expr            : equalityExpr                              #ExprTop;

equalityExpr    : relationalExpr ('==' relationalExpr)*     #ExprEq;

relationalExpr  : addSubExpr ('<' addSubExpr)*              #ExprLt;

addSubExpr      : multExpr (('+' | '-') multExpr)*          #ExprAddSub;

multExpr        : restExpr ('*' restExpr)*                  #ExprMult;

restExpr        : ID '[' expr ']'                           #ExprArrayAccess
                | ID '(' exprList? ')'                      #ExprFuncCall
                | ID                                        #ExprId
                | literal                                   #ExprLiteral
                | '(' expr ')'                              #ExprParen
                ;

exprList        : expr (',' expr)*                          #ListExpr;

literal         : STRING_CONSTANT                           #LiteralString
                | INTEGER_CONSTANT                          #LiteralInt
                | FLOAT_CONSTANT                            #LiteralFloat
                | CHAR_CONSTANT                             #LiteralChar
                | 'true'                                    #LiteralTrue
                | 'false'                                   #LiteralFalse
                ;


// Lexer Rules
ID              : [a-zA-Z_] [a-zA-Z0-9]* ;

INTEGER_CONSTANT
                : [0-9]+ ; 

STRING_CONSTANT : '"' [a-zA-Z0-9!,.:_{} ]* '"' ;

CHAR_CONSTANT   : '\'' [a-zA-Z0-9!,.:_{} ] '\'' ;

FLOAT_CONSTANT  : [0-9]+'.'[0-9]+ ;

COMMENT         : '//' ~[\r\n]* -> skip ;

WS              : [ \t\r\n]+ -> skip ;

ASSIGN          : '=' ;
LPAREN          : '(' ;
RPAREN          : ')' ;
LBRACK          : '[' ;
RBRACK          : ']' ;
LBRACE          : '{' ;
RBRACE          : '}' ;
SEMI            : ';' ;
COMA            : ',' ;

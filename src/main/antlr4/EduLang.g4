grammar EduLang;

@header {
package org.example.antlr;
}

program
    : statement* EOF
    ;

statement
    : varDecl
    | assignment
    | whileLoop
    | ifStmt
    | functionDecl
    | functionCall
    | printStmt
    ;

varDecl
    : 'var' ID ':' type ';'
    ;

type
    : 'int'
    | 'float'
    ;

assignment
    : ID ':=' expr ';'
    ;

whileLoop
    : 'while' '(' expr ')' (block | statement* 'end' ';')
    ;

ifStmt
    : 'if' '(' expr ')' (
          thenBlock=block ('else' elseBlock=block)?
        | thenStmts+=statement* ('else' elseStmts+=statement*)? 'end' ';'
      )
    ;

functionDecl
    : 'func' ID '(' paramList? ')' (block | statement* 'end' ';')
    ;

block
    : '{' statement* '}'
    ;

paramList
    : param (',' param)*
    ;

param
    : ID ':' type
    ;

functionCall
    : ID '(' argList? ')' ';'
    ;

argList
    : expr (',' expr)*
    ;

printStmt
    : 'print' '(' expr ')' ';'
    ;

expr
    : '-' expr                    #unaryMinus
    | expr op=('*'|'/') expr      #mulDiv
    | expr op=('+'|'-') expr      #addSub
    | expr op=('<'|'>'|'<='|'>=') expr #relational
    | expr op=('=='|'!=') expr    #equality
    | '(' expr ')'                #parenExpr
    | castExpr                    #cast
    | STRING                      #string
    | NUMBER                      #number
    | ID                          #id
    ;

castExpr
    : '(' type ')' expr
    ;

VAR     : 'var';
FUNC    : 'func';
PRINT   : 'print';
IF      : 'if';
ELSE    : 'else';
WHILE   : 'while';
END     : 'end';
INT     : 'int';
FLOAT   : 'float';

LPAREN      : '(';
RPAREN      : ')';
LBRACE      : '{';
RBRACE      : '}';
COLON       : ':';
SEMI        : ';';
COMMA       : ',';
ASSIGN      : '=';
COLON_ASSIGN: ':=';

PLUS    : '+';
MINUS   : '-';
MUL     : '*';
DIV     : '/';
EQ      : '==';
NEQ     : '!=';
LT      : '<';
LE      : '<=';
GT      : '>';
GE      : '>=';

ID      : [a-zA-Z_][a-zA-Z_0-9]* ;
NUMBER  : [0-9]+ ;
STRING  : '"' (~["\\] | '\\' .)* '"' ;

LINE_COMMENT  : '//' ~[\r\n]* -> skip ;
BLOCK_COMMENT : '/*' .*? '*/' -> skip ;

WS : [ \t\r\n]+ -> skip ;

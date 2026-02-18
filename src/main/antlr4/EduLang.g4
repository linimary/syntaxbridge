grammar EduLang;

@header {
package org.example.antlr;
}

program : statement* EOF ;

statement
    : varDecl
    | assignment
    | whileLoop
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
    : 'while' '(' expr ')' statement* 'end' ';'
    ;

printStmt
    : 'print' '(' expr ')' ';'
    ;

expr
    : '-' expr                #unaryMinus
    | expr op=('*'|'/') expr  #mulDiv
    | expr op=('+'|'-') expr  #addSub
    | expr op='<' expr        #relational
    | '(' expr ')'            #parenExpr
    | castExpr                #cast
    | STRING                  #string
    | NUMBER                  #number
    | ID                      #id
    ;

castExpr
    : '(' type ')' expr
    ;

ID : [a-zA-Z_][a-zA-Z_0-9]* ;
NUMBER : [0-9]+ ;
STRING : '"' (~["\\] | '\\' .)* '"' ;

WS : [ \t\r\n]+ -> skip ;

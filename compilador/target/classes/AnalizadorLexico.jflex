package com.automatasapiens;

import java_cup.runtime.Symbol; // Importación oficial del entorno runtime de CUP

%%

%public
%class AnalizadorLexico
%unicode
%cup
%line
%column

/* --- EXPRESIONES REGULARES BÁSICAS (Macros) --- */
Letra = [a-zA-Z]
Digito = [0-9]
Identificador = {Letra}({Letra}|{Digito})*
Numero = {Digito}+(\.{Digito}+)?
EspacioBlanco = [ \t\r\n]+

%%

/* --- REGLAS LÉXICAS Y PALABRAS RESERVADAS --- */

/* Tipos de Datos Primitivos */
"entero"     { return new Symbol(sym.ENTERO, yyline, yycolumn); }
"decimal"    { return new Symbol(sym.DECIMAL, yyline, yycolumn); }
"booleano"   { return new Symbol(sym.BOOLEANO, yyline, yycolumn); }
"cadena"     { return new Symbol(sym.CADENA_TIPO, yyline, yycolumn); }
"Vacio"      { return new Symbol(sym.VACIO, yyline, yycolumn); }

/* Estructuras de Control y Sentencias */
"Clase"       { return new Symbol(sym.CLASE, yyline, yycolumn); }
"Constructor" { return new Symbol(sym.CONSTRUCTOR, yyline, yycolumn); }
"Método"      { return new Symbol(sym.METODO, yyline, yycolumn); }
"Inicio"      { return new Symbol(sym.INICIO, yyline, yycolumn); }
"Si"          { return new Symbol(sym.SI, yyline, yycolumn); }
"Sino"        { return new Symbol(sym.SINO, yyline, yycolumn); }
"Mientras"    { return new Symbol(sym.MIENTRAS, yyline, yycolumn); }
"Retornar"    { return new Symbol(sym.RETORNAR, yyline, yycolumn); }
"Mostrar"     { return new Symbol(sym.MOSTRAR, yyline, yycolumn); }
"Romper"      { return new Symbol(sym.ROMPER, yyline, yycolumn); }
"Nuevo"       { return new Symbol(sym.NUEVO, yyline, yycolumn); }
"privado"     { return new Symbol(sym.PRIVADO, yyline, yycolumn); }
"publico"     { return new Symbol(sym.PUBLICO, yyline, yycolumn); }
"Para"        { return new Symbol(sym.PARA, yyline, yycolumn); }
"Segun"       { return new Symbol(sym.SEGUN, yyline, yycolumn); }
"Caso"        { return new Symbol(sym.CASO, yyline, yycolumn); }
"Defecto"     { return new Symbol(sym.DEFECTO, yyline, yycolumn); }
"Lista"       { return new Symbol(sym.LISTA, yyline, yycolumn); }
"Pila"        { return new Symbol(sym.PILA, yyline, yycolumn); }
"Vector"      { return new Symbol(sym.VECTOR, yyline, yycolumn); }
"Arbol"       { return new Symbol(sym.ARBOL, yyline, yycolumn); }

/* Literales Booleanos */
"verdadero"   { return new Symbol(sym.VERDADERO, yyline, yycolumn); }
"falso"       { return new Symbol(sym.FALSO, yyline, yycolumn); }

/* Operadores Aritméticos, Relacionales y Lógicos */
"+"           { return new Symbol(sym.MAS, yyline, yycolumn, yytext()); }
"-"           { return new Symbol(sym.MENOS, yyline, yycolumn, yytext()); }
"*"           { return new Symbol(sym.POR, yyline, yycolumn, yytext()); }
"/"           { return new Symbol(sym.DIV, yyline, yycolumn, yytext()); }
"=="          { return new Symbol(sym.IGUALIGUAL, yyline, yycolumn, yytext()); }
"!="          { return new Symbol(sym.DISTINTO, yyline, yycolumn, yytext()); }
"<"           { return new Symbol(sym.MENOR, yyline, yycolumn, yytext()); }
">"           { return new Symbol(sym.MAYOR, yyline, yycolumn, yytext()); }
"="           { return new Symbol(sym.ASIGNACION, yyline, yycolumn, yytext()); }
"&&"          { return new Symbol(sym.AND, yyline, yycolumn, yytext()); }
"||"          { return new Symbol(sym.OR, yyline, yycolumn, yytext()); }

/* Símbolos Especiales (Puntuadores) */
"{"           { return new Symbol(sym.LLLAVE, yyline, yycolumn, yytext()); }
"}"           { return new Symbol(sym.RLLAVE, yyline, yycolumn, yytext()); }
"("           { return new Symbol(sym.LPAR, yyline, yycolumn, yytext()); }
")"           { return new Symbol(sym.RPAR, yyline, yycolumn, yytext()); }
"["           { return new Symbol(sym.LBRACK, yyline, yycolumn, yytext()); }
"]"           { return new Symbol(sym.RBRACK, yyline, yycolumn, yytext()); }
";"           { return new Symbol(sym.PUNTOYCOMA, yyline, yycolumn, yytext()); }
","           { return new Symbol(sym.COMA, yyline, yycolumn, yytext()); }
"."           { return new Symbol(sym.PUNTO, yyline, yycolumn, yytext()); }

/* Literales Dinámicos con paso de posición y lexema (yytext()) */
{Identificador} { return new Symbol(sym.ID, yyline, yycolumn, yytext()); }
{Numero}        { return new Symbol(sym.NUMERO, yyline, yycolumn, yytext()); }

/* Cadenas de Texto */
\"([^\"\\]|\\.)*\" { return new Symbol(sym.LITERAL_CADENA, yyline, yycolumn, yytext()); }

/* Ignorar comentarios de una sola línea */
"//".* { /* Ignorar comentario de línea */ }

/* Ignorar Espacios en Blanco */
{EspacioBlanco} { /* Ignorar espacios */ }

/* Manejo de Errores Léxicos Globales */
. { 
    throw new java.io.IOException("Error Léxico: Carácter no reconocido '" + yytext() + 
                          "' en la línea " + (yyline+1) + ", columna " + (yycolumn+1)); 
}
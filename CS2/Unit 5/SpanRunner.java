//(c) A+ Computer Science
//www.apluscompsci.com

//Name -

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class SpanRunner
{
	public static void main( String args[] ) throws IOException
	{
		SpanishToEnglish trans = new SpanishToEnglish();

		String[] data = {
			"rearrancar reboot",
			"pantalla screen",
			"texto text",
			"virus virus",
			"tinta ink",
			"mitad half",
			"interno internal",
			"memoria memory",
			"papel paper",
			"energia power",
			"fallo bug",
			"pelo hair",
			"el the",
			"dos two",
			"todas all",
			"en in",
			"de of",
			"los the",
			"comprar buy",
			"tarde afternoon",
			"quieres want",
			"muchachos boys",
			"tienen have",
			"ordenador computer",
			"con with",
			"antes before",
			"vacio empty",
			"tu you",
			"hambre hunger",
			"contaminado corrupt",
			"a to",
			"una a",
			"la the",
			"cafe brown",
			"su your",
			"es is",
			"quiero want",
			"vamos go",
			"mi my",
			"barco ship",
			"nosotros we",
			"casa house",
			"yo i",
			"borrar delete",
			"necesita necessary",
			"despues after"
		};

		for(String e : data){
			trans.putEntry(e);
		}

		out.println("====    MAP CONTENTS    ====");
		out.println();
		out.println(trans.toString());
		out.println();

		String[] sentences = {
			"yo quiero una ordenador virus",
			"todas de los muchachos tienen interno memoria",
			"mi pelo es cafe",
			"tu quieres tinta con su papel",
			"rearrancar el ordenador a vacio el pantalla"
		};

		for(String s : sentences){
			out.println(trans.translate(s));
		}
	}
}

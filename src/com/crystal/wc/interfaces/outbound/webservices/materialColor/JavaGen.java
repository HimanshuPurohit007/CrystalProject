package com.crystal.wc.interfaces.outbound.webservices.materialColor;

import org.apache.axis.wsdl.WSDL2Java;

public class JavaGen {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String[] a = {"-D", "-s","-Strue","-pcom.crystal.wc.interfaces.outbound.webservices.materialColor","out_PLMMaterialColor.wsdl"};
		String[] b = {}; // prints help
		WSDL2Java.main(a);

	}

}

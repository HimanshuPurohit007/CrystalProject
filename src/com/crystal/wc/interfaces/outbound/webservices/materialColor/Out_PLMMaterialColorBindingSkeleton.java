/**
 * Out_PLMMaterialColorBindingSkeleton.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.materialColor;

public class Out_PLMMaterialColorBindingSkeleton implements com.crystal.wc.interfaces.outbound.webservices.materialColor.Out_PLMMaterialColor, org.apache.axis.wsdl.Skeleton {
    private com.crystal.wc.interfaces.outbound.webservices.materialColor.Out_PLMMaterialColor impl;
    private static java.util.Map _myOperations = new java.util.Hashtable();
    private static java.util.Collection _myOperationsList = new java.util.ArrayList();

    /**
    * Returns List of OperationDesc objects with this name
    */
    public static java.util.List getOperationDescByName(java.lang.String methodName) {
        return (java.util.List)_myOperations.get(methodName);
    }

    /**
    * Returns Collection of OperationDescs
    */
    public static java.util.Collection getOperationDescs() {
        return _myOperationsList;
    }

    static {
        org.apache.axis.description.OperationDesc _oper;
        org.apache.axis.description.FaultDesc _fault;
        org.apache.axis.description.ParameterDesc [] _params;
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("urn:hilanet:mm:materiales:a_pdm", "PLMMaterialColor"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("urn:hilanet:mm:materiales:a_pdm", "PLMMaterialColor"), com.crystal.wc.interfaces.outbound.webservices.materialColor.PLMMaterialColorRow[].class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("send", _params, null);
        _oper.setElementQName(new javax.xml.namespace.QName("", "send"));
        _oper.setSoapAction("http://sap.com/xi/WebService/soap1.1");
        _myOperationsList.add(_oper);
        if (_myOperations.get("send") == null) {
            _myOperations.put("send", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("send")).add(_oper);
    }

    public Out_PLMMaterialColorBindingSkeleton() {
        this.impl = new com.crystal.wc.interfaces.outbound.webservices.materialColor.Out_PLMMaterialColorBindingImpl();
    }

    public Out_PLMMaterialColorBindingSkeleton(com.crystal.wc.interfaces.outbound.webservices.materialColor.Out_PLMMaterialColor impl) {
        this.impl = impl;
    }
    public void send(com.crystal.wc.interfaces.outbound.webservices.materialColor.PLMMaterialColorRow[] PLMMaterialColor) throws java.rmi.RemoteException
    {
        impl.send(PLMMaterialColor);
    }

}

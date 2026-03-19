/**
 * Out_PLMProductBOMService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

public interface Out_PLMProductBOMService extends javax.xml.rpc.Service {
    public java.lang.String getHTTPS_PortAddress();

    public com.crystal.wc.interfaces.outbound.webservices.product.m7process.ProductBOMReplicar_Out getHTTPS_Port() throws javax.xml.rpc.ServiceException;

    public com.crystal.wc.interfaces.outbound.webservices.product.m7process.ProductBOMReplicar_Out getHTTPS_Port(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getHTTP_PortAddress();

    public com.crystal.wc.interfaces.outbound.webservices.product.m7process.ProductBOMReplicar_Out getHTTP_Port() throws javax.xml.rpc.ServiceException;

    public com.crystal.wc.interfaces.outbound.webservices.product.m7process.ProductBOMReplicar_Out getHTTP_Port(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}


package com.example.hrapplication.crudimportEmployee;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class XmlParser {
    public static List<Employee> parseEmployees(InputStream xmlStream) throws Exception {
        List<Employee> list = new ArrayList<>();

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(xmlStream);
        NodeList nList = doc.getElementsByTagName("employee");

        for (int i = 0; i < nList.getLength(); i++) {
            Element e = (Element) nList.item(i);
            Employee emp = new Employee();
            emp.setId(Long.parseLong(e.getAttribute("id")));
            emp.setFirstname(e.getElementsByTagName("firstname").item(0).getTextContent());
            emp.setLastname(e.getElementsByTagName("lastname").item(0).getTextContent());
            emp.setTitle(e.getElementsByTagName("title").item(0).getTextContent());
            emp.setDivision(e.getElementsByTagName("division").item(0).getTextContent());
            emp.setBuilding(e.getElementsByTagName("building").item(0).getTextContent());
            emp.setRoom(e.getElementsByTagName("room").item(0).getTextContent());
            list.add(emp);
        }
        return list;
    }
}


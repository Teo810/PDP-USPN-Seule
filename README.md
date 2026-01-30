# **SOAP Web Service** 

# **Project:** SOAP Web Service with JAX-WS **Language:** Java **Java version:** Java 8

## **1\. Introduction**

This project implements a **SOAP Web Service** using **JAX-WS** in Java.  
The service exposes simple operations and demonstrates how to exchange both **primitive values** and **objects** using SOAP.  
The service is published locally and tested using **SoapUI**.

## **2\. Technologies Used**

* SOAP (Simple Object Access Protocol)  
* JAX-WS (Java API for XML Web Services)  
* JAXB (for XML object mapping)  
* Java 8  
* SoapUI

## **3\. Project Structure**

src/  
 ├── Application.java  
 ├── MonserviceWeb.java  
 └── Etudiant.java

### **File Roles**

| File | Description |
| ----- | ----- |
| Application.java | Publishes the SOAP service |
| MonserviceWeb.java | Defines web service operations |
| Etudiant.java | Student data model |

## **4\. Service Deployment**

The service is published at:  
http://localhost:8888/

The WSDL file is available at:  
http://localhost:8888/?wsdl

## **5\. Web Service Description**

### **5.1 MonserviceWeb**

The class is exposed as a SOAP service using:  
@WebService(targetNamespace \= "http://www.polytech.fr")  
It provides three operations.

### **5.2 Operations**

#### **🔹 convertir**

Converts a numeric value.

* **Input:** double

* **Output:** double

* **Logic:** multiplies the value by 0.9

#### **🔹 somme**

Calculates the sum of two numbers.

* **Inputs:** two doubles

* **Output:** double

#### **🔹 getEtudiant**

Returns a student object.

* **Input:** integer (identifier)

* **Output:** Etudiant object

## **6\. Etudiant Class**

The Etudiant class represents a **complex SOAP type**.

### **Attributes**

| Attribute | Type |
| ----- | ----- |
| identifiant | int |
| nom | String |
| moyenne | double |

The class uses:

* A default constructor  
* Getters and setters  
* @XmlRootElement annotation for SOAP serialization  

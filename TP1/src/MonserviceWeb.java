// SOAP : Simple Object Access Protocol
// JAX-WS : Java API for XML Web Services
// JAXB : Java Architecture for XML Binding

// URL : Uniforme Resource Locator
// URN Uniforme Resource Name
// URI Uniforme Resource Identifier ...
// URN+URL = URI

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService(targetNamespace = "http://www.polytech.fr")
public class MonserviceWeb {

    @WebMethod(operationName = "convertir")
    public double conversion(@WebParam(name = "montant") double mt) {
        return mt * 0.9;
    }

    @WebMethod(operationName = "somme")
    public double somme(
            @WebParam(name = "parametre1") double a,
            @WebParam(name = "parametre2") double b) {
        return a + b;
    }

    @WebMethod(operationName = "getEtudiant")
    public Etudiant getEtudiant(@WebParam(name = "identifiant") int identifiant) {
        return new Etudiant(1, "Mario", 19);
    }
}


package sw;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para obtenerTaxiMasRentable complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="obtenerTaxiMasRentable">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="cedulaPropietario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "obtenerTaxiMasRentable", propOrder = {
    "cedulaPropietario"
})
public class ObtenerTaxiMasRentable {

    protected String cedulaPropietario;

    /**
     * Obtiene el valor de la propiedad cedulaPropietario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCedulaPropietario() {
        return cedulaPropietario;
    }

    /**
     * Define el valor de la propiedad cedulaPropietario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCedulaPropietario(String value) {
        this.cedulaPropietario = value;
    }

}

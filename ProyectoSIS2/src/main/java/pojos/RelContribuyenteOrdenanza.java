/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pojos;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author diego
 */
@Entity
@Table(name = "rel_contribuyente_ordenanza")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "RelContribuyenteOrdenanza.findAll", query = "SELECT r FROM RelContribuyenteOrdenanza r"),
    @NamedQuery(name = "RelContribuyenteOrdenanza.findById", query = "SELECT r FROM RelContribuyenteOrdenanza r WHERE r.id = :id")})
public class RelContribuyenteOrdenanza implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @JoinColumn(name = "idContribuyente", referencedColumnName = "idContribuyente")
    @ManyToOne
    private Contribuyente idContribuyente;
    @JoinColumn(name = "idOrdenanza", referencedColumnName = "id")
    @ManyToOne
    private Ordenanza idOrdenanza;

    public RelContribuyenteOrdenanza() {
    }

    public RelContribuyenteOrdenanza(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Contribuyente getIdContribuyente() {
        return idContribuyente;
    }

    public void setIdContribuyente(Contribuyente idContribuyente) {
        this.idContribuyente = idContribuyente;
    }

    public Ordenanza getIdOrdenanza() {
        return idOrdenanza;
    }

    public void setIdOrdenanza(Ordenanza idOrdenanza) {
        this.idOrdenanza = idOrdenanza;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RelContribuyenteOrdenanza)) {
            return false;
        }
        RelContribuyenteOrdenanza other = (RelContribuyenteOrdenanza) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pojos.RelContribuyenteOrdenanza[ id=" + id + " ]";
    }
    
}

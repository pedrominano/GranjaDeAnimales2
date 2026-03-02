/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package animales;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Objects;

public abstract class Animal {

    protected String codigo;
    private LocalDate fechaNacimiento;
    private char sexo;
    private double peso;
    
    /**
     * Constructor de la clase Animal.
     * Crea un nuevo objeto Animal con un código identificativo, fecha de nacimiento, sexo y peso.
     * Realiza validaciones sobre los parámetros:
     * El código debe tener exactamente 5 caracteres que sean dígitos (0-9) o letras minúsculas (a-z)
     * El sexo debe ser 'M' (hembra) o 'H' (macho).
     * El peso debe ser un valor positivo mayor que cero.
     * La fecha de nacimiento debe estar en formato ISO-8601 (yyyy-MM-dd) válido.
     * Si algún parámetro no cumple estas condiciones, se lanza una excepción IllegalArgumentException
     * 
     * @param codigo El código identificativo del animal, compuesto por 5 caracteres alfanuméricos en minúscula
     * @param fechaNacimiento La fecha de nacimiento del animal en formato "yyyy-MM-dd"
     * @param sexo El sexo del animal, 'M' para macho o 'H' para hembra
     * @param peso El peso del animal en kilogramos, debe ser mayor que 0
     * @throws IllegalArgumentException si el código no cumple el patrón, el sexo es incorrecto, el peso no es positivo o la fecha no tiene un formato válido.
     */
    public Animal(String codigo, String fechaNacimiento, char sexo, double peso) {

        LocalDate fecha;

        if (!codigo.matches("[0-9a-z]{5}") || (sexo != 'M' && sexo != 'H') || (peso <= 0)) {
            throw new IllegalArgumentException();
        } else {

            try {
                fecha = LocalDate.parse(fechaNacimiento);
            } catch (DateTimeParseException ex) {
                throw new IllegalArgumentException();
            }
            this.codigo = codigo;
            this.fechaNacimiento = fecha;
            this.sexo = sexo;
            this.peso = peso;
        }
    }
    
    /**
     * Método para obtener el código del animal
     * @return codigo Devuelve el código del animal
     */
    public String getCodigo() {
        return codigo;
    }
    
    /**
     * Método para modificar el código de animal
     * @param codigo El código del animal formado por 5 caracteres entre números y letras minúsculas.
     * @throws IllegalArgumentException si el código no cumple el patrón.
     */
    public void setCodigo(String codigo) {
        if (!codigo.matches("[0-9a-z]{5}")) {
            throw new IllegalArgumentException();
        } else {
            this.codigo = codigo;
        }
    }
    
    /**
     * Método para obtener la fecha de nacimiento del animal
     * @return fechaNacimiento Devuelve la fecha de nacimiento del animal en formato fecha local.
     */
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Método para modificar la fecha de nacimiento del animal
     * @param fechaNacimiento Fecha de nacimiento del animal en formato "yyyy-MM-dd".
     * @throws IllegalArgumentException la fecha no tiene un formato válido.
     */
    public void setFechaNacimiento(String fechaNacimiento) {
        LocalDate fecha;

        try {
            fecha = LocalDate.parse(fechaNacimiento);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException();
        }

        this.fechaNacimiento = fecha;
    }
    
    /**
     * Método para obtener el sexo del animal
     * @return sexo Devuelve el sexo indicado del animal.
     */
    public char getSexo() {
        return sexo;
    }
    
    /**
     * Método para modificar el sexo del animal.
     * @param sexo El sexo del animal. Debe introducirse "M" para macho o "H" para hembra.
     */
    public void setSexo(char sexo) {
        if ((sexo != 'M' && sexo != 'H')) {
            throw new IllegalArgumentException();
        } else {
            this.sexo = sexo;
        }
    }
    
    /**
     * Método para obtener el peso del animal
     * @return peso Devuelve el peso del animal positivo y mayor que 0.
     */
    public double getPeso() {
        return peso;
    }

    /**
     * Método para modificar el peso del animal
     * @param peso Peso del animal. Debe ser positivo y mayor que 0.
     * @throws IllegalArgumentException si el peso no cumple con los requisitos de ser positivo y mayor que 0.
     */
    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException();
        } else {
            this.peso = peso;
        }
    }

    /**
     * Método que genera un código largo único basado en el código y fecha de nacimiento del animal. 
     * @return hash Códígo único basado en el código del animal y su fecha de nacimiento.
     */
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 19 * hash + Objects.hashCode(this.codigo);
        hash = 19 * hash + Objects.hashCode(this.fechaNacimiento);
        hash = 19 * hash + this.sexo;
        hash = 19 * hash + (int) (Double.doubleToLongBits(this.peso) ^ (Double.doubleToLongBits(this.peso) >>> 32));
        return hash;
    }

    /**
     * Método para comparar dos animales.
     * @param obj Animal con el que se quiere comparar. Debe ser un objeto de la misma clase Animal.
     * @return boolean Devuelve verdadero (true) si los dos animales son iguales. Devuelve falso si alguna de sus características (variables) entre ambos no es igual.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Animal other = (Animal) obj;
        if (this.sexo != other.sexo) {
            return false;
        }
        if (Double.doubleToLongBits(this.peso) != Double.doubleToLongBits(other.peso)) {
            return false;
        }
        if (!Objects.equals(this.codigo, other.codigo)) {
            return false;
        }
        if (!Objects.equals(this.fechaNacimiento, other.fechaNacimiento)) {
            return false;
        }
        return true;
    }

    /**
     * Método que devuelve una cadena de texto mostrando las características del animal.
     * @return String Cadena de texto formada por la concatenación del código, fecha de nacimiento, sexo y peso, del animal.
     */
    @Override
    public String toString() {
        return "Animal{" + "codigo=" + codigo + ", fechaNacimiento=" + fechaNacimiento + ", sexo=" + sexo + ", peso=" + peso + '}';
    }

    /**
     * Método abstracto para las subclases
     * @return Devolverá el sonido específico de cada subclase de animal
     */
    public abstract String hacerSonido();

     /**
     * Método abstracto para las subclases
     * @return Devolverá el comportamiento de alegría específico de cada subclase de animal
     */
    public abstract String alegrarse();

    /**
     * Método abstracto para las subclases
     * @return Devolverá el comportamiento de enfado específico de cada subclase de animal
     */
    public abstract String enfadarse();

    /**
     * Método abstracto para las subclases
     * @return Devolverá el tipo específico de cada subclase de animal
     */
    public abstract String queSoy();

}

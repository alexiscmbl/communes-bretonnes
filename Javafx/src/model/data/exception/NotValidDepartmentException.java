package model.data.exception;
/**
 * Classe permettant de créer une Exception spécifique pour les départements invalides.
 */
public class NotValidDepartmentException extends Exception {
    public NotValidDepartmentException(String msg) {
        super(msg);
    }
}

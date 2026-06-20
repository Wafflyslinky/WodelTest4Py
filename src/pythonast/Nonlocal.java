/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Nonlocal</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Nonlocal#getNames <em>Names</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getNonlocal()
 * @model
 * @generated
 */
public interface Nonlocal extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Names</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Names</em>' attribute list.
	 * @see pythonast.PythonastPackage#getNonlocal_Names()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getNames();

} // Nonlocal

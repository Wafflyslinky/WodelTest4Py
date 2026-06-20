/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Global</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Global#getNames <em>Names</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getGlobal()
 * @model
 * @generated
 */
public interface Global extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Names</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Names</em>' attribute list.
	 * @see pythonast.PythonastPackage#getGlobal_Names()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getNames();

} // Global

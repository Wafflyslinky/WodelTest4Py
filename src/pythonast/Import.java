/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Import</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Import#getNames <em>Names</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getImport()
 * @model
 * @generated
 */
public interface Import extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Names</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Alias}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Names</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getImport_Names()
	 * @model containment="true"
	 * @generated
	 */
	EList<Alias> getNames();

} // Import

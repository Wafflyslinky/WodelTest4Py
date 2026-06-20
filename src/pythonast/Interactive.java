/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Interactive</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Interactive#getBody <em>Body</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getInteractive()
 * @model
 * @generated
 */
public interface Interactive extends Mod, NamedElement {
	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getInteractive_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

} // Interactive

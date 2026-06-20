/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Module</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Module#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.Module#getType_ignores <em>Type ignores</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getModule()
 * @model
 * @generated
 */
public interface Module extends Mod, NamedElement {
	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getModule_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

	/**
	 * Returns the value of the '<em><b>Type ignores</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.TypeIgnore}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type ignores</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getModule_Type_ignores()
	 * @model containment="true"
	 * @generated
	 */
	EList<TypeIgnore> getType_ignores();

} // Module

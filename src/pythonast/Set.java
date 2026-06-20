/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Set</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Set#getElts <em>Elts</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getSet()
 * @model
 * @generated
 */
public interface Set extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Elts</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Elts</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getSet_Elts()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getElts();

} // Set

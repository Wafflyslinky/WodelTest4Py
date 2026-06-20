/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Delete</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Delete#getTargets <em>Targets</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getDelete()
 * @model
 * @generated
 */
public interface Delete extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Targets</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Targets</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getDelete_Targets()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getTargets();

} // Delete

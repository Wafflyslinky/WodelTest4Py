/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Joined Str</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.JoinedStr#getValues <em>Values</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getJoinedStr()
 * @model
 * @generated
 */
public interface JoinedStr extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Values</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Values</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getJoinedStr_Values()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getValues();

} // JoinedStr

/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Function Type</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.FunctionType#getArgtypes <em>Argtypes</em>}</li>
 *   <li>{@link pythonast.FunctionType#getReturns <em>Returns</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getFunctionType()
 * @model
 * @generated
 */
public interface FunctionType extends Mod, NamedElement {
	/**
	 * Returns the value of the '<em><b>Argtypes</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Argtypes</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getFunctionType_Argtypes()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getArgtypes();

	/**
	 * Returns the value of the '<em><b>Returns</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Returns</em>' containment reference.
	 * @see #setReturns(ExpressionBase)
	 * @see pythonast.PythonastPackage#getFunctionType_Returns()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getReturns();

	/**
	 * Sets the value of the '{@link pythonast.FunctionType#getReturns <em>Returns</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Returns</em>' containment reference.
	 * @see #getReturns()
	 * @generated
	 */
	void setReturns(ExpressionBase value);

} // FunctionType

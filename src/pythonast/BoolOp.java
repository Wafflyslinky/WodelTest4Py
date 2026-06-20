/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Bool Op</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.BoolOp#getOp <em>Op</em>}</li>
 *   <li>{@link pythonast.BoolOp#getValues <em>Values</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getBoolOp()
 * @model
 * @generated
 */
public interface BoolOp extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Op</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Op</em>' containment reference.
	 * @see #setOp(BoolOpKind)
	 * @see pythonast.PythonastPackage#getBoolOp_Op()
	 * @model containment="true" required="true"
	 * @generated
	 */
	BoolOpKind getOp();

	/**
	 * Sets the value of the '{@link pythonast.BoolOp#getOp <em>Op</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Op</em>' containment reference.
	 * @see #getOp()
	 * @generated
	 */
	void setOp(BoolOpKind value);

	/**
	 * Returns the value of the '<em><b>Values</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Values</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getBoolOp_Values()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getValues();

} // BoolOp

/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Unary Op</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.UnaryOp#getOp <em>Op</em>}</li>
 *   <li>{@link pythonast.UnaryOp#getOperand <em>Operand</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getUnaryOp()
 * @model
 * @generated
 */
public interface UnaryOp extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Op</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Op</em>' containment reference.
	 * @see #setOp(UnaryOpKind)
	 * @see pythonast.PythonastPackage#getUnaryOp_Op()
	 * @model containment="true" required="true"
	 * @generated
	 */
	UnaryOpKind getOp();

	/**
	 * Sets the value of the '{@link pythonast.UnaryOp#getOp <em>Op</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Op</em>' containment reference.
	 * @see #getOp()
	 * @generated
	 */
	void setOp(UnaryOpKind value);

	/**
	 * Returns the value of the '<em><b>Operand</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operand</em>' containment reference.
	 * @see #setOperand(ExpressionBase)
	 * @see pythonast.PythonastPackage#getUnaryOp_Operand()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getOperand();

	/**
	 * Sets the value of the '{@link pythonast.UnaryOp#getOperand <em>Operand</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operand</em>' containment reference.
	 * @see #getOperand()
	 * @generated
	 */
	void setOperand(ExpressionBase value);

} // UnaryOp

/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Bin Op</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.BinOp#getLeft <em>Left</em>}</li>
 *   <li>{@link pythonast.BinOp#getOp <em>Op</em>}</li>
 *   <li>{@link pythonast.BinOp#getRight <em>Right</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getBinOp()
 * @model
 * @generated
 */
public interface BinOp extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Left</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Left</em>' containment reference.
	 * @see #setLeft(ExpressionBase)
	 * @see pythonast.PythonastPackage#getBinOp_Left()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getLeft();

	/**
	 * Sets the value of the '{@link pythonast.BinOp#getLeft <em>Left</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Left</em>' containment reference.
	 * @see #getLeft()
	 * @generated
	 */
	void setLeft(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Op</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Op</em>' containment reference.
	 * @see #setOp(OperatorKind)
	 * @see pythonast.PythonastPackage#getBinOp_Op()
	 * @model containment="true" required="true"
	 * @generated
	 */
	OperatorKind getOp();

	/**
	 * Sets the value of the '{@link pythonast.BinOp#getOp <em>Op</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Op</em>' containment reference.
	 * @see #getOp()
	 * @generated
	 */
	void setOp(OperatorKind value);

	/**
	 * Returns the value of the '<em><b>Right</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Right</em>' containment reference.
	 * @see #setRight(ExpressionBase)
	 * @see pythonast.PythonastPackage#getBinOp_Right()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getRight();

	/**
	 * Sets the value of the '{@link pythonast.BinOp#getRight <em>Right</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Right</em>' containment reference.
	 * @see #getRight()
	 * @generated
	 */
	void setRight(ExpressionBase value);

} // BinOp

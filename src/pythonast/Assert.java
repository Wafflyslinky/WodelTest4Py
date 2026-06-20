/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Assert</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Assert#getTest <em>Test</em>}</li>
 *   <li>{@link pythonast.Assert#getMsg <em>Msg</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getAssert()
 * @model
 * @generated
 */
public interface Assert extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Test</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Test</em>' containment reference.
	 * @see #setTest(ExpressionBase)
	 * @see pythonast.PythonastPackage#getAssert_Test()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getTest();

	/**
	 * Sets the value of the '{@link pythonast.Assert#getTest <em>Test</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Test</em>' containment reference.
	 * @see #getTest()
	 * @generated
	 */
	void setTest(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Msg</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Msg</em>' containment reference.
	 * @see #setMsg(ExpressionBase)
	 * @see pythonast.PythonastPackage#getAssert_Msg()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getMsg();

	/**
	 * Sets the value of the '{@link pythonast.Assert#getMsg <em>Msg</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Msg</em>' containment reference.
	 * @see #getMsg()
	 * @generated
	 */
	void setMsg(ExpressionBase value);

} // Assert

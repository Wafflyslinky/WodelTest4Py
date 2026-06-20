/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>If Exp</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.IfExp#getTest <em>Test</em>}</li>
 *   <li>{@link pythonast.IfExp#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.IfExp#getOrelse <em>Orelse</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getIfExp()
 * @model
 * @generated
 */
public interface IfExp extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Test</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Test</em>' containment reference.
	 * @see #setTest(ExpressionBase)
	 * @see pythonast.PythonastPackage#getIfExp_Test()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getTest();

	/**
	 * Sets the value of the '{@link pythonast.IfExp#getTest <em>Test</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Test</em>' containment reference.
	 * @see #getTest()
	 * @generated
	 */
	void setTest(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference.
	 * @see #setBody(ExpressionBase)
	 * @see pythonast.PythonastPackage#getIfExp_Body()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getBody();

	/**
	 * Sets the value of the '{@link pythonast.IfExp#getBody <em>Body</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Body</em>' containment reference.
	 * @see #getBody()
	 * @generated
	 */
	void setBody(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Orelse</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Orelse</em>' containment reference.
	 * @see #setOrelse(ExpressionBase)
	 * @see pythonast.PythonastPackage#getIfExp_Orelse()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getOrelse();

	/**
	 * Sets the value of the '{@link pythonast.IfExp#getOrelse <em>Orelse</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Orelse</em>' containment reference.
	 * @see #getOrelse()
	 * @generated
	 */
	void setOrelse(ExpressionBase value);

} // IfExp

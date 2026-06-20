/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Lambda</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Lambda#getArgs <em>Args</em>}</li>
 *   <li>{@link pythonast.Lambda#getBody <em>Body</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getLambda()
 * @model
 * @generated
 */
public interface Lambda extends ExpressionBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Args</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Args</em>' containment reference.
	 * @see #setArgs(Arguments)
	 * @see pythonast.PythonastPackage#getLambda_Args()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Arguments getArgs();

	/**
	 * Sets the value of the '{@link pythonast.Lambda#getArgs <em>Args</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Args</em>' containment reference.
	 * @see #getArgs()
	 * @generated
	 */
	void setArgs(Arguments value);

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference.
	 * @see #setBody(ExpressionBase)
	 * @see pythonast.PythonastPackage#getLambda_Body()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getBody();

	/**
	 * Sets the value of the '{@link pythonast.Lambda#getBody <em>Body</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Body</em>' containment reference.
	 * @see #getBody()
	 * @generated
	 */
	void setBody(ExpressionBase value);

} // Lambda

/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Expression</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Expression#getBody <em>Body</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getExpression()
 * @model
 * @generated
 */
public interface Expression extends Mod, NamedElement {
	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference.
	 * @see #setBody(ExpressionBase)
	 * @see pythonast.PythonastPackage#getExpression_Body()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getBody();

	/**
	 * Sets the value of the '{@link pythonast.Expression#getBody <em>Body</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Body</em>' containment reference.
	 * @see #getBody()
	 * @generated
	 */
	void setBody(ExpressionBase value);

} // Expression

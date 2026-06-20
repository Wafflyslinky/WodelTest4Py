/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>With Item</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.WithItem#getContext_expr <em>Context expr</em>}</li>
 *   <li>{@link pythonast.WithItem#getOptional_vars <em>Optional vars</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getWithItem()
 * @model
 * @generated
 */
public interface WithItem extends AST, NamedElement {
	/**
	 * Returns the value of the '<em><b>Context expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Context expr</em>' containment reference.
	 * @see #setContext_expr(ExpressionBase)
	 * @see pythonast.PythonastPackage#getWithItem_Context_expr()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getContext_expr();

	/**
	 * Sets the value of the '{@link pythonast.WithItem#getContext_expr <em>Context expr</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Context expr</em>' containment reference.
	 * @see #getContext_expr()
	 * @generated
	 */
	void setContext_expr(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Optional vars</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Optional vars</em>' containment reference.
	 * @see #setOptional_vars(ExpressionBase)
	 * @see pythonast.PythonastPackage#getWithItem_Optional_vars()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getOptional_vars();

	/**
	 * Sets the value of the '{@link pythonast.WithItem#getOptional_vars <em>Optional vars</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Optional vars</em>' containment reference.
	 * @see #getOptional_vars()
	 * @generated
	 */
	void setOptional_vars(ExpressionBase value);

} // WithItem

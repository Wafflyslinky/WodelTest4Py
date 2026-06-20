/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Type Var</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.TypeVar#getBound <em>Bound</em>}</li>
 *   <li>{@link pythonast.TypeVar#getDefault_value <em>Default value</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getTypeVar()
 * @model
 * @generated
 */
public interface TypeVar extends TypeParamBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Bound</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bound</em>' containment reference.
	 * @see #setBound(ExpressionBase)
	 * @see pythonast.PythonastPackage#getTypeVar_Bound()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getBound();

	/**
	 * Sets the value of the '{@link pythonast.TypeVar#getBound <em>Bound</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bound</em>' containment reference.
	 * @see #getBound()
	 * @generated
	 */
	void setBound(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Default value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Default value</em>' containment reference.
	 * @see #setDefault_value(ExpressionBase)
	 * @see pythonast.PythonastPackage#getTypeVar_Default_value()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getDefault_value();

	/**
	 * Sets the value of the '{@link pythonast.TypeVar#getDefault_value <em>Default value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Default value</em>' containment reference.
	 * @see #getDefault_value()
	 * @generated
	 */
	void setDefault_value(ExpressionBase value);

} // TypeVar

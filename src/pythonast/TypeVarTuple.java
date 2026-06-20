/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Type Var Tuple</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.TypeVarTuple#getDefault_value <em>Default value</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getTypeVarTuple()
 * @model
 * @generated
 */
public interface TypeVarTuple extends TypeParamBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Default value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Default value</em>' containment reference.
	 * @see #setDefault_value(ExpressionBase)
	 * @see pythonast.PythonastPackage#getTypeVarTuple_Default_value()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getDefault_value();

	/**
	 * Sets the value of the '{@link pythonast.TypeVarTuple#getDefault_value <em>Default value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Default value</em>' containment reference.
	 * @see #getDefault_value()
	 * @generated
	 */
	void setDefault_value(ExpressionBase value);

} // TypeVarTuple

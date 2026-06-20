/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match Value</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchValue#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchValue()
 * @model
 * @generated
 */
public interface MatchValue extends PatternBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' containment reference.
	 * @see #setValue(ExpressionBase)
	 * @see pythonast.PythonastPackage#getMatchValue_Value()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getValue();

	/**
	 * Sets the value of the '{@link pythonast.MatchValue#getValue <em>Value</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' containment reference.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(ExpressionBase value);

} // MatchValue

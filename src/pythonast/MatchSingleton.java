/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match Singleton</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchSingleton#getValue <em>Value</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchSingleton()
 * @model
 * @generated
 */
public interface MatchSingleton extends PatternBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(String)
	 * @see pythonast.PythonastPackage#getMatchSingleton_Value()
	 * @model dataType="pythonast.ConstantValue" required="true"
	 * @generated
	 */
	String getValue();

	/**
	 * Sets the value of the '{@link pythonast.MatchSingleton#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(String value);

} // MatchSingleton

/**
 */
package pythonast;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match As</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchAs#getPattern <em>Pattern</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchAs()
 * @model
 * @generated
 */
public interface MatchAs extends PatternBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Pattern</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pattern</em>' containment reference.
	 * @see #setPattern(PatternBase)
	 * @see pythonast.PythonastPackage#getMatchAs_Pattern()
	 * @model containment="true"
	 * @generated
	 */
	PatternBase getPattern();

	/**
	 * Sets the value of the '{@link pythonast.MatchAs#getPattern <em>Pattern</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pattern</em>' containment reference.
	 * @see #getPattern()
	 * @generated
	 */
	void setPattern(PatternBase value);

} // MatchAs

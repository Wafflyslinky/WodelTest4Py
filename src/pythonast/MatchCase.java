/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match Case</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchCase#getPattern <em>Pattern</em>}</li>
 *   <li>{@link pythonast.MatchCase#getGuard <em>Guard</em>}</li>
 *   <li>{@link pythonast.MatchCase#getBody <em>Body</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchCase()
 * @model
 * @generated
 */
public interface MatchCase extends AST, NamedElement {
	/**
	 * Returns the value of the '<em><b>Pattern</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Pattern</em>' containment reference.
	 * @see #setPattern(PatternBase)
	 * @see pythonast.PythonastPackage#getMatchCase_Pattern()
	 * @model containment="true" required="true"
	 * @generated
	 */
	PatternBase getPattern();

	/**
	 * Sets the value of the '{@link pythonast.MatchCase#getPattern <em>Pattern</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Pattern</em>' containment reference.
	 * @see #getPattern()
	 * @generated
	 */
	void setPattern(PatternBase value);

	/**
	 * Returns the value of the '<em><b>Guard</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Guard</em>' containment reference.
	 * @see #setGuard(ExpressionBase)
	 * @see pythonast.PythonastPackage#getMatchCase_Guard()
	 * @model containment="true"
	 * @generated
	 */
	ExpressionBase getGuard();

	/**
	 * Sets the value of the '{@link pythonast.MatchCase#getGuard <em>Guard</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Guard</em>' containment reference.
	 * @see #getGuard()
	 * @generated
	 */
	void setGuard(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatchCase_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

} // MatchCase

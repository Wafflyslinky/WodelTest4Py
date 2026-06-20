/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Match#getSubject <em>Subject</em>}</li>
 *   <li>{@link pythonast.Match#getCases <em>Cases</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatch()
 * @model
 * @generated
 */
public interface Match extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Subject</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Subject</em>' containment reference.
	 * @see #setSubject(ExpressionBase)
	 * @see pythonast.PythonastPackage#getMatch_Subject()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getSubject();

	/**
	 * Sets the value of the '{@link pythonast.Match#getSubject <em>Subject</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Subject</em>' containment reference.
	 * @see #getSubject()
	 * @generated
	 */
	void setSubject(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Cases</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.MatchCase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cases</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatch_Cases()
	 * @model containment="true"
	 * @generated
	 */
	EList<MatchCase> getCases();

} // Match

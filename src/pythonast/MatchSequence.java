/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match Sequence</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchSequence#getPatterns <em>Patterns</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchSequence()
 * @model
 * @generated
 */
public interface MatchSequence extends PatternBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Patterns</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.PatternBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Patterns</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatchSequence_Patterns()
	 * @model containment="true"
	 * @generated
	 */
	EList<PatternBase> getPatterns();

} // MatchSequence

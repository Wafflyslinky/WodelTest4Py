/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match Or</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchOr#getPatterns <em>Patterns</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchOr()
 * @model
 * @generated
 */
public interface MatchOr extends PatternBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Patterns</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.PatternBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Patterns</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatchOr_Patterns()
	 * @model containment="true"
	 * @generated
	 */
	EList<PatternBase> getPatterns();

} // MatchOr

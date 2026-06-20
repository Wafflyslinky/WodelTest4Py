/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match Mapping</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchMapping#getKeys <em>Keys</em>}</li>
 *   <li>{@link pythonast.MatchMapping#getPatterns <em>Patterns</em>}</li>
 *   <li>{@link pythonast.MatchMapping#getRest <em>Rest</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchMapping()
 * @model
 * @generated
 */
public interface MatchMapping extends PatternBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Keys</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Keys</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatchMapping_Keys()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getKeys();

	/**
	 * Returns the value of the '<em><b>Patterns</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.PatternBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Patterns</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatchMapping_Patterns()
	 * @model containment="true"
	 * @generated
	 */
	EList<PatternBase> getPatterns();

	/**
	 * Returns the value of the '<em><b>Rest</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rest</em>' attribute.
	 * @see #setRest(String)
	 * @see pythonast.PythonastPackage#getMatchMapping_Rest()
	 * @model
	 * @generated
	 */
	String getRest();

	/**
	 * Sets the value of the '{@link pythonast.MatchMapping#getRest <em>Rest</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rest</em>' attribute.
	 * @see #getRest()
	 * @generated
	 */
	void setRest(String value);

} // MatchMapping

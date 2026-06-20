/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Match Class</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.MatchClass#getCls <em>Cls</em>}</li>
 *   <li>{@link pythonast.MatchClass#getPatterns <em>Patterns</em>}</li>
 *   <li>{@link pythonast.MatchClass#getKwd_attrs <em>Kwd attrs</em>}</li>
 *   <li>{@link pythonast.MatchClass#getKwd_patterns <em>Kwd patterns</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getMatchClass()
 * @model
 * @generated
 */
public interface MatchClass extends PatternBase, NamedElement {
	/**
	 * Returns the value of the '<em><b>Cls</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cls</em>' containment reference.
	 * @see #setCls(ExpressionBase)
	 * @see pythonast.PythonastPackage#getMatchClass_Cls()
	 * @model containment="true" required="true"
	 * @generated
	 */
	ExpressionBase getCls();

	/**
	 * Sets the value of the '{@link pythonast.MatchClass#getCls <em>Cls</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cls</em>' containment reference.
	 * @see #getCls()
	 * @generated
	 */
	void setCls(ExpressionBase value);

	/**
	 * Returns the value of the '<em><b>Patterns</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.PatternBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Patterns</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatchClass_Patterns()
	 * @model containment="true"
	 * @generated
	 */
	EList<PatternBase> getPatterns();

	/**
	 * Returns the value of the '<em><b>Kwd attrs</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kwd attrs</em>' attribute list.
	 * @see pythonast.PythonastPackage#getMatchClass_Kwd_attrs()
	 * @model unique="false"
	 * @generated
	 */
	EList<String> getKwd_attrs();

	/**
	 * Returns the value of the '<em><b>Kwd patterns</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.PatternBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kwd patterns</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getMatchClass_Kwd_patterns()
	 * @model containment="true"
	 * @generated
	 */
	EList<PatternBase> getKwd_patterns();

} // MatchClass

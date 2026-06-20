/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Arguments</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.Arguments#getPosonlyargs <em>Posonlyargs</em>}</li>
 *   <li>{@link pythonast.Arguments#getArgs <em>Args</em>}</li>
 *   <li>{@link pythonast.Arguments#getVararg <em>Vararg</em>}</li>
 *   <li>{@link pythonast.Arguments#getKwonlyargs <em>Kwonlyargs</em>}</li>
 *   <li>{@link pythonast.Arguments#getKw_defaults <em>Kw defaults</em>}</li>
 *   <li>{@link pythonast.Arguments#getKwarg <em>Kwarg</em>}</li>
 *   <li>{@link pythonast.Arguments#getDefaults <em>Defaults</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getArguments()
 * @model
 * @generated
 */
public interface Arguments extends AST, NamedElement {
	/**
	 * Returns the value of the '<em><b>Posonlyargs</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Arg}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Posonlyargs</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getArguments_Posonlyargs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Arg> getPosonlyargs();

	/**
	 * Returns the value of the '<em><b>Args</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Arg}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Args</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getArguments_Args()
	 * @model containment="true"
	 * @generated
	 */
	EList<Arg> getArgs();

	/**
	 * Returns the value of the '<em><b>Vararg</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Vararg</em>' containment reference.
	 * @see #setVararg(Arg)
	 * @see pythonast.PythonastPackage#getArguments_Vararg()
	 * @model containment="true"
	 * @generated
	 */
	Arg getVararg();

	/**
	 * Sets the value of the '{@link pythonast.Arguments#getVararg <em>Vararg</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Vararg</em>' containment reference.
	 * @see #getVararg()
	 * @generated
	 */
	void setVararg(Arg value);

	/**
	 * Returns the value of the '<em><b>Kwonlyargs</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Arg}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kwonlyargs</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getArguments_Kwonlyargs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Arg> getKwonlyargs();

	/**
	 * Returns the value of the '<em><b>Kw defaults</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kw defaults</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getArguments_Kw_defaults()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getKw_defaults();

	/**
	 * Returns the value of the '<em><b>Kwarg</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kwarg</em>' containment reference.
	 * @see #setKwarg(Arg)
	 * @see pythonast.PythonastPackage#getArguments_Kwarg()
	 * @model containment="true"
	 * @generated
	 */
	Arg getKwarg();

	/**
	 * Sets the value of the '{@link pythonast.Arguments#getKwarg <em>Kwarg</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kwarg</em>' containment reference.
	 * @see #getKwarg()
	 * @generated
	 */
	void setKwarg(Arg value);

	/**
	 * Returns the value of the '<em><b>Defaults</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Defaults</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getArguments_Defaults()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getDefaults();

} // Arguments

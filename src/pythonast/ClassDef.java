/**
 */
package pythonast;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Class Def</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link pythonast.ClassDef#getBases <em>Bases</em>}</li>
 *   <li>{@link pythonast.ClassDef#getKeywords <em>Keywords</em>}</li>
 *   <li>{@link pythonast.ClassDef#getBody <em>Body</em>}</li>
 *   <li>{@link pythonast.ClassDef#getDecorator_list <em>Decorator list</em>}</li>
 *   <li>{@link pythonast.ClassDef#getType_params <em>Type params</em>}</li>
 * </ul>
 *
 * @see pythonast.PythonastPackage#getClassDef()
 * @model
 * @generated
 */
public interface ClassDef extends Stmt, NamedElement {
	/**
	 * Returns the value of the '<em><b>Bases</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bases</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getClassDef_Bases()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getBases();

	/**
	 * Returns the value of the '<em><b>Keywords</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Keyword}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Keywords</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getClassDef_Keywords()
	 * @model containment="true"
	 * @generated
	 */
	EList<Keyword> getKeywords();

	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.Stmt}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getClassDef_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Stmt> getBody();

	/**
	 * Returns the value of the '<em><b>Decorator list</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.ExpressionBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Decorator list</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getClassDef_Decorator_list()
	 * @model containment="true"
	 * @generated
	 */
	EList<ExpressionBase> getDecorator_list();

	/**
	 * Returns the value of the '<em><b>Type params</b></em>' containment reference list.
	 * The list contents are of type {@link pythonast.TypeParamBase}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type params</em>' containment reference list.
	 * @see pythonast.PythonastPackage#getClassDef_Type_params()
	 * @model containment="true"
	 * @generated
	 */
	EList<TypeParamBase> getType_params();

} // ClassDef

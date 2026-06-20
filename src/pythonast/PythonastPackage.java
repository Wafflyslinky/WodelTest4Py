/**
 */
package pythonast;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see pythonast.PythonastFactory
 * @model kind="package"
 * @generated
 */
public interface PythonastPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "pythonast";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.python.org/pythonast/3.14";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "pyast";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	PythonastPackage eINSTANCE = pythonast.impl.PythonastPackageImpl.init();

	/**
	 * The meta object id for the '{@link pythonast.impl.ASTImpl <em>AST</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ASTImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAST()
	 * @generated
	 */
	int AST = 0;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AST__LINENO = 0;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AST__COL_OFFSET = 1;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AST__END_LINENO = 2;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AST__END_COL_OFFSET = 3;

	/**
	 * The number of structural features of the '<em>AST</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AST_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>AST</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AST_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.NamedElementImpl <em>Named Element</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.NamedElementImpl
	 * @see pythonast.impl.PythonastPackageImpl#getNamedElement()
	 * @generated
	 */
	int NAMED_ELEMENT = 1;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Named Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT_FEATURE_COUNT = AST_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Named Element</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_ELEMENT_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ModImpl <em>Mod</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ModImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMod()
	 * @generated
	 */
	int MOD = 2;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Mod</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Mod</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.StmtImpl <em>Stmt</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.StmtImpl
	 * @see pythonast.impl.PythonastPackageImpl#getStmt()
	 * @generated
	 */
	int STMT = 3;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STMT__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STMT__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STMT__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STMT__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Stmt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STMT_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Stmt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STMT_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ExpressionBaseImpl <em>Expression Base</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ExpressionBaseImpl
	 * @see pythonast.impl.PythonastPackageImpl#getExpressionBase()
	 * @generated
	 */
	int EXPRESSION_BASE = 4;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_BASE__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_BASE__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_BASE__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_BASE__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Expression Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_BASE_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Expression Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_BASE_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ExprContextImpl <em>Expr Context</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ExprContextImpl
	 * @see pythonast.impl.PythonastPackageImpl#getExprContext()
	 * @generated
	 */
	int EXPR_CONTEXT = 5;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_CONTEXT__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_CONTEXT__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_CONTEXT__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_CONTEXT__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Expr Context</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_CONTEXT_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Expr Context</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_CONTEXT_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.BoolOpKindImpl <em>Bool Op Kind</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.BoolOpKindImpl
	 * @see pythonast.impl.PythonastPackageImpl#getBoolOpKind()
	 * @generated
	 */
	int BOOL_OP_KIND = 6;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_KIND__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_KIND__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_KIND__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_KIND__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Bool Op Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_KIND_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Bool Op Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_KIND_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.OperatorKindImpl <em>Operator Kind</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.OperatorKindImpl
	 * @see pythonast.impl.PythonastPackageImpl#getOperatorKind()
	 * @generated
	 */
	int OPERATOR_KIND = 7;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OPERATOR_KIND__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OPERATOR_KIND__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OPERATOR_KIND__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OPERATOR_KIND__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Operator Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OPERATOR_KIND_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Operator Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OPERATOR_KIND_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.UnaryOpKindImpl <em>Unary Op Kind</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.UnaryOpKindImpl
	 * @see pythonast.impl.PythonastPackageImpl#getUnaryOpKind()
	 * @generated
	 */
	int UNARY_OP_KIND = 8;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_KIND__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_KIND__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_KIND__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_KIND__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Unary Op Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_KIND_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Unary Op Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_KIND_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.CmpOpKindImpl <em>Cmp Op Kind</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.CmpOpKindImpl
	 * @see pythonast.impl.PythonastPackageImpl#getCmpOpKind()
	 * @generated
	 */
	int CMP_OP_KIND = 9;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CMP_OP_KIND__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CMP_OP_KIND__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CMP_OP_KIND__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CMP_OP_KIND__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Cmp Op Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CMP_OP_KIND_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Cmp Op Kind</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CMP_OP_KIND_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ExcepthandlerBaseImpl <em>Excepthandler Base</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ExcepthandlerBaseImpl
	 * @see pythonast.impl.PythonastPackageImpl#getExcepthandlerBase()
	 * @generated
	 */
	int EXCEPTHANDLER_BASE = 10;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_BASE__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_BASE__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_BASE__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_BASE__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Excepthandler Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_BASE_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Excepthandler Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_BASE_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.PatternBaseImpl <em>Pattern Base</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.PatternBaseImpl
	 * @see pythonast.impl.PythonastPackageImpl#getPatternBase()
	 * @generated
	 */
	int PATTERN_BASE = 11;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_BASE__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_BASE__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_BASE__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_BASE__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Pattern Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_BASE_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Pattern Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PATTERN_BASE_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TypeParamBaseImpl <em>Type Param Base</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TypeParamBaseImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTypeParamBase()
	 * @generated
	 */
	int TYPE_PARAM_BASE = 12;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_PARAM_BASE__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_PARAM_BASE__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_PARAM_BASE__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_PARAM_BASE__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The number of structural features of the '<em>Type Param Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_PARAM_BASE_FEATURE_COUNT = AST_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Type Param Base</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_PARAM_BASE_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ModuleImpl <em>Module</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ModuleImpl
	 * @see pythonast.impl.PythonastPackageImpl#getModule()
	 * @generated
	 */
	int MODULE = 13;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE__LINENO = MOD__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE__COL_OFFSET = MOD__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE__END_LINENO = MOD__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE__END_COL_OFFSET = MOD__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE__NAME = MOD_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE__BODY = MOD_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Type ignores</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE__TYPE_IGNORES = MOD_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Module</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE_FEATURE_COUNT = MOD_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Module</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MODULE_OPERATION_COUNT = MOD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.InteractiveImpl <em>Interactive</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.InteractiveImpl
	 * @see pythonast.impl.PythonastPackageImpl#getInteractive()
	 * @generated
	 */
	int INTERACTIVE = 14;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE__LINENO = MOD__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE__COL_OFFSET = MOD__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE__END_LINENO = MOD__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE__END_COL_OFFSET = MOD__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE__NAME = MOD_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE__BODY = MOD_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Interactive</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE_FEATURE_COUNT = MOD_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Interactive</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERACTIVE_OPERATION_COUNT = MOD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ExpressionImpl <em>Expression</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ExpressionImpl
	 * @see pythonast.impl.PythonastPackageImpl#getExpression()
	 * @generated
	 */
	int EXPRESSION = 15;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__LINENO = MOD__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__COL_OFFSET = MOD__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__END_LINENO = MOD__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__END_COL_OFFSET = MOD__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__NAME = MOD_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION__BODY = MOD_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_FEATURE_COUNT = MOD_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_OPERATION_COUNT = MOD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.FunctionTypeImpl <em>Function Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.FunctionTypeImpl
	 * @see pythonast.impl.PythonastPackageImpl#getFunctionType()
	 * @generated
	 */
	int FUNCTION_TYPE = 16;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE__LINENO = MOD__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE__COL_OFFSET = MOD__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE__END_LINENO = MOD__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE__END_COL_OFFSET = MOD__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE__NAME = MOD_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Argtypes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE__ARGTYPES = MOD_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Returns</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE__RETURNS = MOD_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Function Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE_FEATURE_COUNT = MOD_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Function Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_TYPE_OPERATION_COUNT = MOD_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.FunctionDefImpl <em>Function Def</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.FunctionDefImpl
	 * @see pythonast.impl.PythonastPackageImpl#getFunctionDef()
	 * @generated
	 */
	int FUNCTION_DEF = 17;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Args</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__ARGS = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__BODY = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Decorator list</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__DECORATOR_LIST = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Returns</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__RETURNS = STMT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__TYPE_COMMENT = STMT_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Type params</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF__TYPE_PARAMS = STMT_FEATURE_COUNT + 6;

	/**
	 * The number of structural features of the '<em>Function Def</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF_FEATURE_COUNT = STMT_FEATURE_COUNT + 7;

	/**
	 * The number of operations of the '<em>Function Def</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNCTION_DEF_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AsyncFunctionDefImpl <em>Async Function Def</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AsyncFunctionDefImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAsyncFunctionDef()
	 * @generated
	 */
	int ASYNC_FUNCTION_DEF = 18;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Args</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__ARGS = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__BODY = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Decorator list</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__DECORATOR_LIST = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Returns</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__RETURNS = STMT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__TYPE_COMMENT = STMT_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Type params</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF__TYPE_PARAMS = STMT_FEATURE_COUNT + 6;

	/**
	 * The number of structural features of the '<em>Async Function Def</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF_FEATURE_COUNT = STMT_FEATURE_COUNT + 7;

	/**
	 * The number of operations of the '<em>Async Function Def</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FUNCTION_DEF_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ClassDefImpl <em>Class Def</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ClassDefImpl
	 * @see pythonast.impl.PythonastPackageImpl#getClassDef()
	 * @generated
	 */
	int CLASS_DEF = 19;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Bases</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__BASES = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Keywords</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__KEYWORDS = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__BODY = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Decorator list</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__DECORATOR_LIST = STMT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Type params</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF__TYPE_PARAMS = STMT_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Class Def</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF_FEATURE_COUNT = STMT_FEATURE_COUNT + 6;

	/**
	 * The number of operations of the '<em>Class Def</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLASS_DEF_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ReturnImpl <em>Return</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ReturnImpl
	 * @see pythonast.impl.PythonastPackageImpl#getReturn()
	 * @generated
	 */
	int RETURN = 20;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN__VALUE = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Return</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN_FEATURE_COUNT = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Return</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.DeleteImpl <em>Delete</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.DeleteImpl
	 * @see pythonast.impl.PythonastPackageImpl#getDelete()
	 * @generated
	 */
	int DELETE = 21;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Targets</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE__TARGETS = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Delete</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE_FEATURE_COUNT = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Delete</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DELETE_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AssignImpl <em>Assign</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AssignImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAssign()
	 * @generated
	 */
	int ASSIGN = 22;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Targets</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__TARGETS = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__VALUE = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN__TYPE_COMMENT = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSIGN_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TypeAliasImpl <em>Type Alias</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TypeAliasImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTypeAlias()
	 * @generated
	 */
	int TYPE_ALIAS = 23;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Name Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__NAME_EXPR = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Type params</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__TYPE_PARAMS = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS__VALUE = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Type Alias</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Type Alias</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_ALIAS_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AugAssignImpl <em>Aug Assign</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AugAssignImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAugAssign()
	 * @generated
	 */
	int AUG_ASSIGN = 24;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__TARGET = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Op</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__OP = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN__VALUE = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Aug Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Aug Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUG_ASSIGN_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AnnAssignImpl <em>Ann Assign</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AnnAssignImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAnnAssign()
	 * @generated
	 */
	int ANN_ASSIGN = 25;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__TARGET = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Annotation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__ANNOTATION = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__VALUE = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Simple</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN__SIMPLE = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Ann Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN_FEATURE_COUNT = STMT_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Ann Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ANN_ASSIGN_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ForImpl <em>For</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ForImpl
	 * @see pythonast.impl.PythonastPackageImpl#getFor()
	 * @generated
	 */
	int FOR = 26;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__TARGET = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Iter</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__ITER = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__BODY = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Orelse</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__ORELSE = STMT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR__TYPE_COMMENT = STMT_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>For</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR_FEATURE_COUNT = STMT_FEATURE_COUNT + 6;

	/**
	 * The number of operations of the '<em>For</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FOR_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AsyncForImpl <em>Async For</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AsyncForImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAsyncFor()
	 * @generated
	 */
	int ASYNC_FOR = 27;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__TARGET = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Iter</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__ITER = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__BODY = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Orelse</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__ORELSE = STMT_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR__TYPE_COMMENT = STMT_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Async For</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR_FEATURE_COUNT = STMT_FEATURE_COUNT + 6;

	/**
	 * The number of operations of the '<em>Async For</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_FOR_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.WhileImpl <em>While</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.WhileImpl
	 * @see pythonast.impl.PythonastPackageImpl#getWhile()
	 * @generated
	 */
	int WHILE = 28;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Test</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__TEST = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__BODY = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Orelse</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE__ORELSE = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>While</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>While</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WHILE_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.IfImpl <em>If</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.IfImpl
	 * @see pythonast.impl.PythonastPackageImpl#getIf()
	 * @generated
	 */
	int IF = 29;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Test</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__TEST = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__BODY = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Orelse</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__ORELSE = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>If</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>If</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.WithImpl <em>With</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.WithImpl
	 * @see pythonast.impl.PythonastPackageImpl#getWith()
	 * @generated
	 */
	int WITH = 30;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Items</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__ITEMS = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__BODY = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH__TYPE_COMMENT = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>With</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>With</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AsyncWithImpl <em>Async With</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AsyncWithImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAsyncWith()
	 * @generated
	 */
	int ASYNC_WITH = 31;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Items</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__ITEMS = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__BODY = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH__TYPE_COMMENT = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Async With</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Async With</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASYNC_WITH_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchImpl <em>Match</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatch()
	 * @generated
	 */
	int MATCH = 32;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Subject</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__SUBJECT = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Cases</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__CASES = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Match</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_FEATURE_COUNT = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Match</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.RaiseImpl <em>Raise</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.RaiseImpl
	 * @see pythonast.impl.PythonastPackageImpl#getRaise()
	 * @generated
	 */
	int RAISE = 33;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Exc</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE__EXC = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Cause</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE__CAUSE = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Raise</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE_FEATURE_COUNT = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Raise</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RAISE_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TryImpl <em>Try</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TryImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTry()
	 * @generated
	 */
	int TRY = 34;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__BODY = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Handlers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__HANDLERS = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Orelse</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__ORELSE = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Finalbody</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY__FINALBODY = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Try</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_FEATURE_COUNT = STMT_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Try</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TryStarImpl <em>Try Star</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TryStarImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTryStar()
	 * @generated
	 */
	int TRY_STAR = 35;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__BODY = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Handlers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__HANDLERS = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Orelse</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__ORELSE = STMT_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Finalbody</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR__FINALBODY = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Try Star</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR_FEATURE_COUNT = STMT_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Try Star</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRY_STAR_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AssertImpl <em>Assert</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AssertImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAssert()
	 * @generated
	 */
	int ASSERT = 36;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Test</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT__TEST = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Msg</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT__MSG = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Assert</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT_FEATURE_COUNT = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Assert</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ASSERT_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ImportImpl <em>Import</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ImportImpl
	 * @see pythonast.impl.PythonastPackageImpl#getImport()
	 * @generated
	 */
	int IMPORT = 37;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Names</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT__NAMES = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Import</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FEATURE_COUNT = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Import</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ImportFromImpl <em>Import From</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ImportFromImpl
	 * @see pythonast.impl.PythonastPackageImpl#getImportFrom()
	 * @generated
	 */
	int IMPORT_FROM = 38;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Module</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__MODULE = STMT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Names</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__NAMES = STMT_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Level</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM__LEVEL = STMT_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Import From</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM_FEATURE_COUNT = STMT_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Import From</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IMPORT_FROM_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.GlobalImpl <em>Global</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.GlobalImpl
	 * @see pythonast.impl.PythonastPackageImpl#getGlobal()
	 * @generated
	 */
	int GLOBAL = 39;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Names</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL__NAMES = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Global</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL_FEATURE_COUNT = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Global</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GLOBAL_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.NonlocalImpl <em>Nonlocal</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.NonlocalImpl
	 * @see pythonast.impl.PythonastPackageImpl#getNonlocal()
	 * @generated
	 */
	int NONLOCAL = 40;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Names</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL__NAMES = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Nonlocal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL_FEATURE_COUNT = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Nonlocal</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NONLOCAL_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ExprImpl <em>Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ExprImpl
	 * @see pythonast.impl.PythonastPackageImpl#getExpr()
	 * @generated
	 */
	int EXPR = 41;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR__VALUE = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_FEATURE_COUNT = STMT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPR_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.PassImpl <em>Pass</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.PassImpl
	 * @see pythonast.impl.PythonastPackageImpl#getPass()
	 * @generated
	 */
	int PASS = 42;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PASS__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PASS__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PASS__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PASS__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PASS__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Pass</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PASS_FEATURE_COUNT = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Pass</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PASS_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.BreakImpl <em>Break</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.BreakImpl
	 * @see pythonast.impl.PythonastPackageImpl#getBreak()
	 * @generated
	 */
	int BREAK = 43;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BREAK__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BREAK__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BREAK__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BREAK__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BREAK__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Break</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BREAK_FEATURE_COUNT = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Break</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BREAK_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ContinueImpl <em>Continue</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ContinueImpl
	 * @see pythonast.impl.PythonastPackageImpl#getContinue()
	 * @generated
	 */
	int CONTINUE = 44;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTINUE__LINENO = STMT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTINUE__COL_OFFSET = STMT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTINUE__END_LINENO = STMT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTINUE__END_COL_OFFSET = STMT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTINUE__NAME = STMT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Continue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTINUE_FEATURE_COUNT = STMT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Continue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTINUE_OPERATION_COUNT = STMT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.BoolOpImpl <em>Bool Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.BoolOpImpl
	 * @see pythonast.impl.PythonastPackageImpl#getBoolOp()
	 * @generated
	 */
	int BOOL_OP = 45;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Op</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP__OP = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Values</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP__VALUES = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Bool Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Bool Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOL_OP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.NamedExprImpl <em>Named Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.NamedExprImpl
	 * @see pythonast.impl.PythonastPackageImpl#getNamedExpr()
	 * @generated
	 */
	int NAMED_EXPR = 46;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR__TARGET = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Named Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Named Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAMED_EXPR_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.BinOpImpl <em>Bin Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.BinOpImpl
	 * @see pythonast.impl.PythonastPackageImpl#getBinOp()
	 * @generated
	 */
	int BIN_OP = 47;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Left</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__LEFT = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Op</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__OP = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Right</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP__RIGHT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Bin Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Bin Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIN_OP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.UnaryOpImpl <em>Unary Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.UnaryOpImpl
	 * @see pythonast.impl.PythonastPackageImpl#getUnaryOp()
	 * @generated
	 */
	int UNARY_OP = 48;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Op</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP__OP = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Operand</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP__OPERAND = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Unary Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Unary Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNARY_OP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.LambdaImpl <em>Lambda</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.LambdaImpl
	 * @see pythonast.impl.PythonastPackageImpl#getLambda()
	 * @generated
	 */
	int LAMBDA = 49;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Args</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA__ARGS = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA__BODY = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Lambda</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Lambda</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAMBDA_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.IfExpImpl <em>If Exp</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.IfExpImpl
	 * @see pythonast.impl.PythonastPackageImpl#getIfExp()
	 * @generated
	 */
	int IF_EXP = 50;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Test</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__TEST = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__BODY = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Orelse</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP__ORELSE = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>If Exp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>If Exp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_EXP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.DictImpl <em>Dict</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.DictImpl
	 * @see pythonast.impl.PythonastPackageImpl#getDict()
	 * @generated
	 */
	int DICT = 51;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Keys</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT__KEYS = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Values</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT__VALUES = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Dict</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Dict</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.SetImpl <em>Set</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.SetImpl
	 * @see pythonast.impl.PythonastPackageImpl#getSet()
	 * @generated
	 */
	int SET = 52;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Elts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET__ELTS = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Set</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Set</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ListCompImpl <em>List Comp</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ListCompImpl
	 * @see pythonast.impl.PythonastPackageImpl#getListComp()
	 * @generated
	 */
	int LIST_COMP = 53;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Elt</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP__ELT = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Generators</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP__GENERATORS = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>List Comp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>List Comp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_COMP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.SetCompImpl <em>Set Comp</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.SetCompImpl
	 * @see pythonast.impl.PythonastPackageImpl#getSetComp()
	 * @generated
	 */
	int SET_COMP = 54;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Elt</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP__ELT = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Generators</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP__GENERATORS = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Set Comp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Set Comp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SET_COMP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.DictCompImpl <em>Dict Comp</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.DictCompImpl
	 * @see pythonast.impl.PythonastPackageImpl#getDictComp()
	 * @generated
	 */
	int DICT_COMP = 55;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Key</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__KEY = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Generators</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP__GENERATORS = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Dict Comp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Dict Comp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DICT_COMP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.GeneratorExpImpl <em>Generator Exp</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.GeneratorExpImpl
	 * @see pythonast.impl.PythonastPackageImpl#getGeneratorExp()
	 * @generated
	 */
	int GENERATOR_EXP = 56;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Elt</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP__ELT = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Generators</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP__GENERATORS = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Generator Exp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Generator Exp</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GENERATOR_EXP_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AwaitImpl <em>Await</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AwaitImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAwait()
	 * @generated
	 */
	int AWAIT = 57;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Await</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Await</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AWAIT_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.YieldImpl <em>Yield</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.YieldImpl
	 * @see pythonast.impl.PythonastPackageImpl#getYield()
	 * @generated
	 */
	int YIELD = 58;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Yield</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Yield</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.YieldFromImpl <em>Yield From</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.YieldFromImpl
	 * @see pythonast.impl.PythonastPackageImpl#getYieldFrom()
	 * @generated
	 */
	int YIELD_FROM = 59;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Yield From</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Yield From</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int YIELD_FROM_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.CompareImpl <em>Compare</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.CompareImpl
	 * @see pythonast.impl.PythonastPackageImpl#getCompare()
	 * @generated
	 */
	int COMPARE = 60;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Left</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__LEFT = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Ops</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__OPS = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Comparators</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE__COMPARATORS = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Compare</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Compare</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARE_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.CallImpl <em>Call</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.CallImpl
	 * @see pythonast.impl.PythonastPackageImpl#getCall()
	 * @generated
	 */
	int CALL = 61;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Func</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__FUNC = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Args</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__ARGS = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Keywords</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL__KEYWORDS = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Call</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Call</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.FormattedValueImpl <em>Formatted Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.FormattedValueImpl
	 * @see pythonast.impl.PythonastPackageImpl#getFormattedValue()
	 * @generated
	 */
	int FORMATTED_VALUE = 62;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Conversion</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__CONVERSION = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Format spec</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE__FORMAT_SPEC = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Formatted Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Formatted Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMATTED_VALUE_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.InterpolationImpl <em>Interpolation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.InterpolationImpl
	 * @see pythonast.impl.PythonastPackageImpl#getInterpolation()
	 * @generated
	 */
	int INTERPOLATION = 63;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Str</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__STR = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Conversion</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__CONVERSION = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Format spec</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION__FORMAT_SPEC = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Interpolation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Interpolation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERPOLATION_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.JoinedStrImpl <em>Joined Str</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.JoinedStrImpl
	 * @see pythonast.impl.PythonastPackageImpl#getJoinedStr()
	 * @generated
	 */
	int JOINED_STR = 64;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Values</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR__VALUES = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Joined Str</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Joined Str</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int JOINED_STR_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TemplateStrImpl <em>Template Str</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TemplateStrImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTemplateStr()
	 * @generated
	 */
	int TEMPLATE_STR = 65;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Values</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR__VALUES = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Template Str</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Template Str</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEMPLATE_STR_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ConstantImpl <em>Constant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ConstantImpl
	 * @see pythonast.impl.PythonastPackageImpl#getConstant()
	 * @generated
	 */
	int CONSTANT = 66;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT__KIND = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Constant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Constant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONSTANT_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AttributeImpl <em>Attribute</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AttributeImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAttribute()
	 * @generated
	 */
	int ATTRIBUTE = 67;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Attr</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__ATTR = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE__CTX = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Attribute</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Attribute</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATTRIBUTE_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.SubscriptImpl <em>Subscript</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.SubscriptImpl
	 * @see pythonast.impl.PythonastPackageImpl#getSubscript()
	 * @generated
	 */
	int SUBSCRIPT = 68;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Slice</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__SLICE = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT__CTX = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Subscript</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Subscript</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUBSCRIPT_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.StarredImpl <em>Starred</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.StarredImpl
	 * @see pythonast.impl.PythonastPackageImpl#getStarred()
	 * @generated
	 */
	int STARRED = 69;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED__VALUE = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED__CTX = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Starred</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Starred</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STARRED_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.NameImpl <em>Name</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.NameImpl
	 * @see pythonast.impl.PythonastPackageImpl#getName_()
	 * @generated
	 */
	int NAME = 70;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME__ID = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME__CTX = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Name</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Name</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NAME_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ListImpl <em>List</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ListImpl
	 * @see pythonast.impl.PythonastPackageImpl#getList()
	 * @generated
	 */
	int LIST = 71;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Elts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST__ELTS = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST__CTX = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>List</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>List</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LIST_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TupleImpl <em>Tuple</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TupleImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTuple()
	 * @generated
	 */
	int TUPLE = 72;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Elts</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE__ELTS = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Ctx</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE__CTX = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Tuple</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Tuple</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TUPLE_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.SliceImpl <em>Slice</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.SliceImpl
	 * @see pythonast.impl.PythonastPackageImpl#getSlice()
	 * @generated
	 */
	int SLICE = 73;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__LINENO = EXPRESSION_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__COL_OFFSET = EXPRESSION_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__END_LINENO = EXPRESSION_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__END_COL_OFFSET = EXPRESSION_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__NAME = EXPRESSION_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Lower</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__LOWER = EXPRESSION_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Upper</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__UPPER = EXPRESSION_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Step</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE__STEP = EXPRESSION_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Slice</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE_FEATURE_COUNT = EXPRESSION_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Slice</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SLICE_OPERATION_COUNT = EXPRESSION_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.LoadImpl <em>Load</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.LoadImpl
	 * @see pythonast.impl.PythonastPackageImpl#getLoad()
	 * @generated
	 */
	int LOAD = 74;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOAD__LINENO = EXPR_CONTEXT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOAD__COL_OFFSET = EXPR_CONTEXT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOAD__END_LINENO = EXPR_CONTEXT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOAD__END_COL_OFFSET = EXPR_CONTEXT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOAD__NAME = EXPR_CONTEXT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Load</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOAD_FEATURE_COUNT = EXPR_CONTEXT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Load</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOAD_OPERATION_COUNT = EXPR_CONTEXT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.StoreImpl <em>Store</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.StoreImpl
	 * @see pythonast.impl.PythonastPackageImpl#getStore()
	 * @generated
	 */
	int STORE = 75;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORE__LINENO = EXPR_CONTEXT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORE__COL_OFFSET = EXPR_CONTEXT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORE__END_LINENO = EXPR_CONTEXT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORE__END_COL_OFFSET = EXPR_CONTEXT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORE__NAME = EXPR_CONTEXT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Store</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORE_FEATURE_COUNT = EXPR_CONTEXT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Store</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORE_OPERATION_COUNT = EXPR_CONTEXT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.DelImpl <em>Del</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.DelImpl
	 * @see pythonast.impl.PythonastPackageImpl#getDel()
	 * @generated
	 */
	int DEL = 76;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEL__LINENO = EXPR_CONTEXT__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEL__COL_OFFSET = EXPR_CONTEXT__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEL__END_LINENO = EXPR_CONTEXT__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEL__END_COL_OFFSET = EXPR_CONTEXT__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEL__NAME = EXPR_CONTEXT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Del</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEL_FEATURE_COUNT = EXPR_CONTEXT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Del</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEL_OPERATION_COUNT = EXPR_CONTEXT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AndImpl <em>And</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AndImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAnd()
	 * @generated
	 */
	int AND = 77;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND__LINENO = BOOL_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND__COL_OFFSET = BOOL_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND__END_LINENO = BOOL_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND__END_COL_OFFSET = BOOL_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND__NAME = BOOL_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>And</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_FEATURE_COUNT = BOOL_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>And</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_OPERATION_COUNT = BOOL_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.OrImpl <em>Or</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.OrImpl
	 * @see pythonast.impl.PythonastPackageImpl#getOr()
	 * @generated
	 */
	int OR = 78;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR__LINENO = BOOL_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR__COL_OFFSET = BOOL_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR__END_LINENO = BOOL_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR__END_COL_OFFSET = BOOL_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR__NAME = BOOL_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Or</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR_FEATURE_COUNT = BOOL_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Or</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR_OPERATION_COUNT = BOOL_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AddImpl <em>Add</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AddImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAdd()
	 * @generated
	 */
	int ADD = 79;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADD__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADD__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADD__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADD__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADD__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Add</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADD_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Add</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ADD_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.SubImpl <em>Sub</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.SubImpl
	 * @see pythonast.impl.PythonastPackageImpl#getSub()
	 * @generated
	 */
	int SUB = 80;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Sub</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Sub</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUB_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MultImpl <em>Mult</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MultImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMult()
	 * @generated
	 */
	int MULT = 81;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Mult</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Mult</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatMultImpl <em>Mat Mult</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatMultImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatMult()
	 * @generated
	 */
	int MAT_MULT = 82;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MAT_MULT__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MAT_MULT__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MAT_MULT__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MAT_MULT__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MAT_MULT__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Mat Mult</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MAT_MULT_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Mat Mult</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MAT_MULT_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.DivImpl <em>Div</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.DivImpl
	 * @see pythonast.impl.PythonastPackageImpl#getDiv()
	 * @generated
	 */
	int DIV = 83;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Div</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Div</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ModOpImpl <em>Mod Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ModOpImpl
	 * @see pythonast.impl.PythonastPackageImpl#getModOp()
	 * @generated
	 */
	int MOD_OP = 84;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OP__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OP__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OP__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OP__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OP__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Mod Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OP_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Mod Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOD_OP_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.PowImpl <em>Pow</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.PowImpl
	 * @see pythonast.impl.PythonastPackageImpl#getPow()
	 * @generated
	 */
	int POW = 85;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POW__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POW__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POW__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POW__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POW__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Pow</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POW_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Pow</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POW_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.LShiftImpl <em>LShift</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.LShiftImpl
	 * @see pythonast.impl.PythonastPackageImpl#getLShift()
	 * @generated
	 */
	int LSHIFT = 86;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LSHIFT__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LSHIFT__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LSHIFT__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LSHIFT__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LSHIFT__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>LShift</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LSHIFT_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>LShift</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LSHIFT_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.RShiftImpl <em>RShift</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.RShiftImpl
	 * @see pythonast.impl.PythonastPackageImpl#getRShift()
	 * @generated
	 */
	int RSHIFT = 87;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RSHIFT__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RSHIFT__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RSHIFT__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RSHIFT__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RSHIFT__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>RShift</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RSHIFT_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>RShift</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RSHIFT_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.BitOrImpl <em>Bit Or</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.BitOrImpl
	 * @see pythonast.impl.PythonastPackageImpl#getBitOr()
	 * @generated
	 */
	int BIT_OR = 88;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_OR__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_OR__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_OR__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_OR__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_OR__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Bit Or</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_OR_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Bit Or</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_OR_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.BitXorImpl <em>Bit Xor</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.BitXorImpl
	 * @see pythonast.impl.PythonastPackageImpl#getBitXor()
	 * @generated
	 */
	int BIT_XOR = 89;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_XOR__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_XOR__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_XOR__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_XOR__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_XOR__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Bit Xor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_XOR_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Bit Xor</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_XOR_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.BitAndImpl <em>Bit And</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.BitAndImpl
	 * @see pythonast.impl.PythonastPackageImpl#getBitAnd()
	 * @generated
	 */
	int BIT_AND = 90;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_AND__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_AND__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_AND__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_AND__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_AND__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Bit And</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_AND_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Bit And</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BIT_AND_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.FloorDivImpl <em>Floor Div</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.FloorDivImpl
	 * @see pythonast.impl.PythonastPackageImpl#getFloorDiv()
	 * @generated
	 */
	int FLOOR_DIV = 91;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLOOR_DIV__LINENO = OPERATOR_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLOOR_DIV__COL_OFFSET = OPERATOR_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLOOR_DIV__END_LINENO = OPERATOR_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLOOR_DIV__END_COL_OFFSET = OPERATOR_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLOOR_DIV__NAME = OPERATOR_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Floor Div</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLOOR_DIV_FEATURE_COUNT = OPERATOR_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Floor Div</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FLOOR_DIV_OPERATION_COUNT = OPERATOR_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.InvertImpl <em>Invert</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.InvertImpl
	 * @see pythonast.impl.PythonastPackageImpl#getInvert()
	 * @generated
	 */
	int INVERT = 92;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERT__LINENO = UNARY_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERT__COL_OFFSET = UNARY_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERT__END_LINENO = UNARY_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERT__END_COL_OFFSET = UNARY_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERT__NAME = UNARY_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Invert</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERT_FEATURE_COUNT = UNARY_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Invert</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INVERT_OPERATION_COUNT = UNARY_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.NotImpl <em>Not</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.NotImpl
	 * @see pythonast.impl.PythonastPackageImpl#getNot()
	 * @generated
	 */
	int NOT = 93;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT__LINENO = UNARY_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT__COL_OFFSET = UNARY_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT__END_LINENO = UNARY_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT__END_COL_OFFSET = UNARY_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT__NAME = UNARY_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Not</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_FEATURE_COUNT = UNARY_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Not</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_OPERATION_COUNT = UNARY_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.UAddImpl <em>UAdd</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.UAddImpl
	 * @see pythonast.impl.PythonastPackageImpl#getUAdd()
	 * @generated
	 */
	int UADD = 94;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UADD__LINENO = UNARY_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UADD__COL_OFFSET = UNARY_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UADD__END_LINENO = UNARY_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UADD__END_COL_OFFSET = UNARY_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UADD__NAME = UNARY_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>UAdd</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UADD_FEATURE_COUNT = UNARY_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>UAdd</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UADD_OPERATION_COUNT = UNARY_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.USubImpl <em>USub</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.USubImpl
	 * @see pythonast.impl.PythonastPackageImpl#getUSub()
	 * @generated
	 */
	int USUB = 95;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USUB__LINENO = UNARY_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USUB__COL_OFFSET = UNARY_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USUB__END_LINENO = UNARY_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USUB__END_COL_OFFSET = UNARY_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USUB__NAME = UNARY_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>USub</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USUB_FEATURE_COUNT = UNARY_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>USub</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int USUB_OPERATION_COUNT = UNARY_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.EqImpl <em>Eq</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.EqImpl
	 * @see pythonast.impl.PythonastPackageImpl#getEq()
	 * @generated
	 */
	int EQ = 96;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQ__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQ__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQ__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQ__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQ__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Eq</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQ_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Eq</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQ_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.NotEqImpl <em>Not Eq</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.NotEqImpl
	 * @see pythonast.impl.PythonastPackageImpl#getNotEq()
	 * @generated
	 */
	int NOT_EQ = 97;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_EQ__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_EQ__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_EQ__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_EQ__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_EQ__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Not Eq</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_EQ_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Not Eq</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_EQ_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.LtImpl <em>Lt</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.LtImpl
	 * @see pythonast.impl.PythonastPackageImpl#getLt()
	 * @generated
	 */
	int LT = 98;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Lt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Lt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.LtEImpl <em>Lt E</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.LtEImpl
	 * @see pythonast.impl.PythonastPackageImpl#getLtE()
	 * @generated
	 */
	int LT_E = 99;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_E__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_E__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_E__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_E__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_E__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Lt E</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_E_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Lt E</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LT_E_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.GtImpl <em>Gt</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.GtImpl
	 * @see pythonast.impl.PythonastPackageImpl#getGt()
	 * @generated
	 */
	int GT = 100;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Gt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Gt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.GtEImpl <em>Gt E</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.GtEImpl
	 * @see pythonast.impl.PythonastPackageImpl#getGtE()
	 * @generated
	 */
	int GT_E = 101;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_E__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_E__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_E__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_E__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_E__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Gt E</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_E_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Gt E</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GT_E_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.IsImpl <em>Is</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.IsImpl
	 * @see pythonast.impl.PythonastPackageImpl#getIs()
	 * @generated
	 */
	int IS = 102;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Is</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Is</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.IsNotImpl <em>Is Not</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.IsNotImpl
	 * @see pythonast.impl.PythonastPackageImpl#getIsNot()
	 * @generated
	 */
	int IS_NOT = 103;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_NOT__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_NOT__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_NOT__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_NOT__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_NOT__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Is Not</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_NOT_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Is Not</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IS_NOT_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.InImpl <em>In</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.InImpl
	 * @see pythonast.impl.PythonastPackageImpl#getIn()
	 * @generated
	 */
	int IN = 104;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>In</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>In</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.NotInImpl <em>Not In</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.NotInImpl
	 * @see pythonast.impl.PythonastPackageImpl#getNotIn()
	 * @generated
	 */
	int NOT_IN = 105;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_IN__LINENO = CMP_OP_KIND__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_IN__COL_OFFSET = CMP_OP_KIND__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_IN__END_LINENO = CMP_OP_KIND__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_IN__END_COL_OFFSET = CMP_OP_KIND__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_IN__NAME = CMP_OP_KIND_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Not In</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_IN_FEATURE_COUNT = CMP_OP_KIND_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Not In</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOT_IN_OPERATION_COUNT = CMP_OP_KIND_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ComprehensionImpl <em>Comprehension</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ComprehensionImpl
	 * @see pythonast.impl.PythonastPackageImpl#getComprehension()
	 * @generated
	 */
	int COMPREHENSION = 106;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Target</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__TARGET = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Iter</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__ITER = AST_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Ifs</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__IFS = AST_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Is async</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION__IS_ASYNC = AST_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Comprehension</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION_FEATURE_COUNT = AST_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Comprehension</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPREHENSION_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ExcepthandlerImpl <em>Excepthandler</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ExcepthandlerImpl
	 * @see pythonast.impl.PythonastPackageImpl#getExcepthandler()
	 * @generated
	 */
	int EXCEPTHANDLER = 107;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__LINENO = EXCEPTHANDLER_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__COL_OFFSET = EXCEPTHANDLER_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__END_LINENO = EXCEPTHANDLER_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__END_COL_OFFSET = EXCEPTHANDLER_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__NAME = EXCEPTHANDLER_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__TYPE = EXCEPTHANDLER_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Alias</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__ALIAS = EXCEPTHANDLER_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER__BODY = EXCEPTHANDLER_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Excepthandler</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_FEATURE_COUNT = EXCEPTHANDLER_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Excepthandler</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXCEPTHANDLER_OPERATION_COUNT = EXCEPTHANDLER_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ArgumentsImpl <em>Arguments</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ArgumentsImpl
	 * @see pythonast.impl.PythonastPackageImpl#getArguments()
	 * @generated
	 */
	int ARGUMENTS = 108;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Posonlyargs</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__POSONLYARGS = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Args</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__ARGS = AST_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Vararg</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__VARARG = AST_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Kwonlyargs</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__KWONLYARGS = AST_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Kw defaults</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__KW_DEFAULTS = AST_FEATURE_COUNT + 5;

	/**
	 * The feature id for the '<em><b>Kwarg</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__KWARG = AST_FEATURE_COUNT + 6;

	/**
	 * The feature id for the '<em><b>Defaults</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS__DEFAULTS = AST_FEATURE_COUNT + 7;

	/**
	 * The number of structural features of the '<em>Arguments</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS_FEATURE_COUNT = AST_FEATURE_COUNT + 8;

	/**
	 * The number of operations of the '<em>Arguments</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARGUMENTS_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ArgImpl <em>Arg</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ArgImpl
	 * @see pythonast.impl.PythonastPackageImpl#getArg()
	 * @generated
	 */
	int ARG = 109;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Arg</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__ARG = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Annotation</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__ANNOTATION = AST_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Type comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG__TYPE_COMMENT = AST_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Arg</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG_FEATURE_COUNT = AST_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Arg</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARG_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.KeywordImpl <em>Keyword</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.KeywordImpl
	 * @see pythonast.impl.PythonastPackageImpl#getKeyword()
	 * @generated
	 */
	int KEYWORD = 110;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Arg</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD__ARG = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD__VALUE = AST_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Keyword</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD_FEATURE_COUNT = AST_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Keyword</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int KEYWORD_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.AliasImpl <em>Alias</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.AliasImpl
	 * @see pythonast.impl.PythonastPackageImpl#getAlias()
	 * @generated
	 */
	int ALIAS = 111;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Name Text</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS__NAME_TEXT = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Asname</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS__ASNAME = AST_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Alias</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS_FEATURE_COUNT = AST_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Alias</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ALIAS_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.WithItemImpl <em>With Item</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.WithItemImpl
	 * @see pythonast.impl.PythonastPackageImpl#getWithItem()
	 * @generated
	 */
	int WITH_ITEM = 112;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Context expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM__CONTEXT_EXPR = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Optional vars</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM__OPTIONAL_VARS = AST_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>With Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM_FEATURE_COUNT = AST_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>With Item</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int WITH_ITEM_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchCaseImpl <em>Match Case</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchCaseImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchCase()
	 * @generated
	 */
	int MATCH_CASE = 113;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Pattern</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__PATTERN = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Guard</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__GUARD = AST_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE__BODY = AST_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Match Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE_FEATURE_COUNT = AST_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Match Case</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CASE_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchValueImpl <em>Match Value</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchValueImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchValue()
	 * @generated
	 */
	int MATCH_VALUE = 114;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE__VALUE = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Match Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Match Value</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_VALUE_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchSingletonImpl <em>Match Singleton</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchSingletonImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchSingleton()
	 * @generated
	 */
	int MATCH_SINGLETON = 115;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON__VALUE = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Match Singleton</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Match Singleton</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SINGLETON_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchSequenceImpl <em>Match Sequence</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchSequenceImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchSequence()
	 * @generated
	 */
	int MATCH_SEQUENCE = 116;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Patterns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE__PATTERNS = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Match Sequence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Match Sequence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_SEQUENCE_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchMappingImpl <em>Match Mapping</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchMappingImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchMapping()
	 * @generated
	 */
	int MATCH_MAPPING = 117;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Keys</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__KEYS = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Patterns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__PATTERNS = PATTERN_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Rest</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING__REST = PATTERN_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Match Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Match Mapping</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_MAPPING_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchClassImpl <em>Match Class</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchClassImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchClass()
	 * @generated
	 */
	int MATCH_CLASS = 118;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Cls</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__CLS = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Patterns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__PATTERNS = PATTERN_BASE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Kwd attrs</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__KWD_ATTRS = PATTERN_BASE_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Kwd patterns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS__KWD_PATTERNS = PATTERN_BASE_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Match Class</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Match Class</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_CLASS_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchStarImpl <em>Match Star</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchStarImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchStar()
	 * @generated
	 */
	int MATCH_STAR = 119;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_STAR__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_STAR__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_STAR__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_STAR__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_STAR__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Match Star</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_STAR_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Match Star</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_STAR_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchAsImpl <em>Match As</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchAsImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchAs()
	 * @generated
	 */
	int MATCH_AS = 120;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Pattern</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS__PATTERN = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Match As</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Match As</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_AS_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.MatchOrImpl <em>Match Or</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.MatchOrImpl
	 * @see pythonast.impl.PythonastPackageImpl#getMatchOr()
	 * @generated
	 */
	int MATCH_OR = 121;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR__LINENO = PATTERN_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR__COL_OFFSET = PATTERN_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR__END_LINENO = PATTERN_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR__END_COL_OFFSET = PATTERN_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR__NAME = PATTERN_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Patterns</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR__PATTERNS = PATTERN_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Match Or</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR_FEATURE_COUNT = PATTERN_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Match Or</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OR_OPERATION_COUNT = PATTERN_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TypeVarImpl <em>Type Var</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TypeVarImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTypeVar()
	 * @generated
	 */
	int TYPE_VAR = 122;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR__LINENO = TYPE_PARAM_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR__COL_OFFSET = TYPE_PARAM_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR__END_LINENO = TYPE_PARAM_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR__END_COL_OFFSET = TYPE_PARAM_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR__NAME = TYPE_PARAM_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Bound</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR__BOUND = TYPE_PARAM_BASE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Default value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR__DEFAULT_VALUE = TYPE_PARAM_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Type Var</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_FEATURE_COUNT = TYPE_PARAM_BASE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Type Var</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_OPERATION_COUNT = TYPE_PARAM_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.ParamSpecImpl <em>Param Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.ParamSpecImpl
	 * @see pythonast.impl.PythonastPackageImpl#getParamSpec()
	 * @generated
	 */
	int PARAM_SPEC = 123;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC__LINENO = TYPE_PARAM_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC__COL_OFFSET = TYPE_PARAM_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC__END_LINENO = TYPE_PARAM_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC__END_COL_OFFSET = TYPE_PARAM_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC__NAME = TYPE_PARAM_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Default value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC__DEFAULT_VALUE = TYPE_PARAM_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Param Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC_FEATURE_COUNT = TYPE_PARAM_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Param Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAM_SPEC_OPERATION_COUNT = TYPE_PARAM_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TypeVarTupleImpl <em>Type Var Tuple</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TypeVarTupleImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTypeVarTuple()
	 * @generated
	 */
	int TYPE_VAR_TUPLE = 124;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE__LINENO = TYPE_PARAM_BASE__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE__COL_OFFSET = TYPE_PARAM_BASE__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE__END_LINENO = TYPE_PARAM_BASE__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE__END_COL_OFFSET = TYPE_PARAM_BASE__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE__NAME = TYPE_PARAM_BASE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Default value</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE__DEFAULT_VALUE = TYPE_PARAM_BASE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Type Var Tuple</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE_FEATURE_COUNT = TYPE_PARAM_BASE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Type Var Tuple</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_VAR_TUPLE_OPERATION_COUNT = TYPE_PARAM_BASE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link pythonast.impl.TypeIgnoreImpl <em>Type Ignore</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see pythonast.impl.TypeIgnoreImpl
	 * @see pythonast.impl.PythonastPackageImpl#getTypeIgnore()
	 * @generated
	 */
	int TYPE_IGNORE = 125;

	/**
	 * The feature id for the '<em><b>Lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE__LINENO = AST__LINENO;

	/**
	 * The feature id for the '<em><b>Col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE__COL_OFFSET = AST__COL_OFFSET;

	/**
	 * The feature id for the '<em><b>End lineno</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE__END_LINENO = AST__END_LINENO;

	/**
	 * The feature id for the '<em><b>End col offset</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE__END_COL_OFFSET = AST__END_COL_OFFSET;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE__NAME = AST_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Linenoty</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE__LINENOTY = AST_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Tag</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE__TAG = AST_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Type Ignore</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE_FEATURE_COUNT = AST_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Type Ignore</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_IGNORE_OPERATION_COUNT = AST_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '<em>Constant Value</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.lang.String
	 * @see pythonast.impl.PythonastPackageImpl#getConstantValue()
	 * @generated
	 */
	int CONSTANT_VALUE = 126;


	/**
	 * Returns the meta object for class '{@link pythonast.AST <em>AST</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>AST</em>'.
	 * @see pythonast.AST
	 * @generated
	 */
	EClass getAST();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AST#getLineno <em>Lineno</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lineno</em>'.
	 * @see pythonast.AST#getLineno()
	 * @see #getAST()
	 * @generated
	 */
	EAttribute getAST_Lineno();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AST#getCol_offset <em>Col offset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Col offset</em>'.
	 * @see pythonast.AST#getCol_offset()
	 * @see #getAST()
	 * @generated
	 */
	EAttribute getAST_Col_offset();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AST#getEnd_lineno <em>End lineno</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>End lineno</em>'.
	 * @see pythonast.AST#getEnd_lineno()
	 * @see #getAST()
	 * @generated
	 */
	EAttribute getAST_End_lineno();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AST#getEnd_col_offset <em>End col offset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>End col offset</em>'.
	 * @see pythonast.AST#getEnd_col_offset()
	 * @see #getAST()
	 * @generated
	 */
	EAttribute getAST_End_col_offset();

	/**
	 * Returns the meta object for class '{@link pythonast.NamedElement <em>Named Element</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Named Element</em>'.
	 * @see pythonast.NamedElement
	 * @generated
	 */
	EClass getNamedElement();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.NamedElement#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see pythonast.NamedElement#getName()
	 * @see #getNamedElement()
	 * @generated
	 */
	EAttribute getNamedElement_Name();

	/**
	 * Returns the meta object for class '{@link pythonast.Mod <em>Mod</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mod</em>'.
	 * @see pythonast.Mod
	 * @generated
	 */
	EClass getMod();

	/**
	 * Returns the meta object for class '{@link pythonast.Stmt <em>Stmt</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Stmt</em>'.
	 * @see pythonast.Stmt
	 * @generated
	 */
	EClass getStmt();

	/**
	 * Returns the meta object for class '{@link pythonast.ExpressionBase <em>Expression Base</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expression Base</em>'.
	 * @see pythonast.ExpressionBase
	 * @generated
	 */
	EClass getExpressionBase();

	/**
	 * Returns the meta object for class '{@link pythonast.ExprContext <em>Expr Context</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expr Context</em>'.
	 * @see pythonast.ExprContext
	 * @generated
	 */
	EClass getExprContext();

	/**
	 * Returns the meta object for class '{@link pythonast.BoolOpKind <em>Bool Op Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bool Op Kind</em>'.
	 * @see pythonast.BoolOpKind
	 * @generated
	 */
	EClass getBoolOpKind();

	/**
	 * Returns the meta object for class '{@link pythonast.OperatorKind <em>Operator Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Operator Kind</em>'.
	 * @see pythonast.OperatorKind
	 * @generated
	 */
	EClass getOperatorKind();

	/**
	 * Returns the meta object for class '{@link pythonast.UnaryOpKind <em>Unary Op Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Unary Op Kind</em>'.
	 * @see pythonast.UnaryOpKind
	 * @generated
	 */
	EClass getUnaryOpKind();

	/**
	 * Returns the meta object for class '{@link pythonast.CmpOpKind <em>Cmp Op Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Cmp Op Kind</em>'.
	 * @see pythonast.CmpOpKind
	 * @generated
	 */
	EClass getCmpOpKind();

	/**
	 * Returns the meta object for class '{@link pythonast.ExcepthandlerBase <em>Excepthandler Base</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Excepthandler Base</em>'.
	 * @see pythonast.ExcepthandlerBase
	 * @generated
	 */
	EClass getExcepthandlerBase();

	/**
	 * Returns the meta object for class '{@link pythonast.PatternBase <em>Pattern Base</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pattern Base</em>'.
	 * @see pythonast.PatternBase
	 * @generated
	 */
	EClass getPatternBase();

	/**
	 * Returns the meta object for class '{@link pythonast.TypeParamBase <em>Type Param Base</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Type Param Base</em>'.
	 * @see pythonast.TypeParamBase
	 * @generated
	 */
	EClass getTypeParamBase();

	/**
	 * Returns the meta object for class '{@link pythonast.Module <em>Module</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Module</em>'.
	 * @see pythonast.Module
	 * @generated
	 */
	EClass getModule();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Module#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.Module#getBody()
	 * @see #getModule()
	 * @generated
	 */
	EReference getModule_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Module#getType_ignores <em>Type ignores</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Type ignores</em>'.
	 * @see pythonast.Module#getType_ignores()
	 * @see #getModule()
	 * @generated
	 */
	EReference getModule_Type_ignores();

	/**
	 * Returns the meta object for class '{@link pythonast.Interactive <em>Interactive</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Interactive</em>'.
	 * @see pythonast.Interactive
	 * @generated
	 */
	EClass getInteractive();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Interactive#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.Interactive#getBody()
	 * @see #getInteractive()
	 * @generated
	 */
	EReference getInteractive_Body();

	/**
	 * Returns the meta object for class '{@link pythonast.Expression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expression</em>'.
	 * @see pythonast.Expression
	 * @generated
	 */
	EClass getExpression();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Expression#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Body</em>'.
	 * @see pythonast.Expression#getBody()
	 * @see #getExpression()
	 * @generated
	 */
	EReference getExpression_Body();

	/**
	 * Returns the meta object for class '{@link pythonast.FunctionType <em>Function Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Function Type</em>'.
	 * @see pythonast.FunctionType
	 * @generated
	 */
	EClass getFunctionType();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.FunctionType#getArgtypes <em>Argtypes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Argtypes</em>'.
	 * @see pythonast.FunctionType#getArgtypes()
	 * @see #getFunctionType()
	 * @generated
	 */
	EReference getFunctionType_Argtypes();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.FunctionType#getReturns <em>Returns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Returns</em>'.
	 * @see pythonast.FunctionType#getReturns()
	 * @see #getFunctionType()
	 * @generated
	 */
	EReference getFunctionType_Returns();

	/**
	 * Returns the meta object for class '{@link pythonast.FunctionDef <em>Function Def</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Function Def</em>'.
	 * @see pythonast.FunctionDef
	 * @generated
	 */
	EClass getFunctionDef();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.FunctionDef#getArgs <em>Args</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Args</em>'.
	 * @see pythonast.FunctionDef#getArgs()
	 * @see #getFunctionDef()
	 * @generated
	 */
	EReference getFunctionDef_Args();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.FunctionDef#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.FunctionDef#getBody()
	 * @see #getFunctionDef()
	 * @generated
	 */
	EReference getFunctionDef_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.FunctionDef#getDecorator_list <em>Decorator list</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Decorator list</em>'.
	 * @see pythonast.FunctionDef#getDecorator_list()
	 * @see #getFunctionDef()
	 * @generated
	 */
	EReference getFunctionDef_Decorator_list();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.FunctionDef#getReturns <em>Returns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Returns</em>'.
	 * @see pythonast.FunctionDef#getReturns()
	 * @see #getFunctionDef()
	 * @generated
	 */
	EReference getFunctionDef_Returns();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.FunctionDef#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.FunctionDef#getType_comment()
	 * @see #getFunctionDef()
	 * @generated
	 */
	EAttribute getFunctionDef_Type_comment();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.FunctionDef#getType_params <em>Type params</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Type params</em>'.
	 * @see pythonast.FunctionDef#getType_params()
	 * @see #getFunctionDef()
	 * @generated
	 */
	EReference getFunctionDef_Type_params();

	/**
	 * Returns the meta object for class '{@link pythonast.AsyncFunctionDef <em>Async Function Def</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Async Function Def</em>'.
	 * @see pythonast.AsyncFunctionDef
	 * @generated
	 */
	EClass getAsyncFunctionDef();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AsyncFunctionDef#getArgs <em>Args</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Args</em>'.
	 * @see pythonast.AsyncFunctionDef#getArgs()
	 * @see #getAsyncFunctionDef()
	 * @generated
	 */
	EReference getAsyncFunctionDef_Args();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.AsyncFunctionDef#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.AsyncFunctionDef#getBody()
	 * @see #getAsyncFunctionDef()
	 * @generated
	 */
	EReference getAsyncFunctionDef_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.AsyncFunctionDef#getDecorator_list <em>Decorator list</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Decorator list</em>'.
	 * @see pythonast.AsyncFunctionDef#getDecorator_list()
	 * @see #getAsyncFunctionDef()
	 * @generated
	 */
	EReference getAsyncFunctionDef_Decorator_list();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AsyncFunctionDef#getReturns <em>Returns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Returns</em>'.
	 * @see pythonast.AsyncFunctionDef#getReturns()
	 * @see #getAsyncFunctionDef()
	 * @generated
	 */
	EReference getAsyncFunctionDef_Returns();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AsyncFunctionDef#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.AsyncFunctionDef#getType_comment()
	 * @see #getAsyncFunctionDef()
	 * @generated
	 */
	EAttribute getAsyncFunctionDef_Type_comment();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.AsyncFunctionDef#getType_params <em>Type params</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Type params</em>'.
	 * @see pythonast.AsyncFunctionDef#getType_params()
	 * @see #getAsyncFunctionDef()
	 * @generated
	 */
	EReference getAsyncFunctionDef_Type_params();

	/**
	 * Returns the meta object for class '{@link pythonast.ClassDef <em>Class Def</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Class Def</em>'.
	 * @see pythonast.ClassDef
	 * @generated
	 */
	EClass getClassDef();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.ClassDef#getBases <em>Bases</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Bases</em>'.
	 * @see pythonast.ClassDef#getBases()
	 * @see #getClassDef()
	 * @generated
	 */
	EReference getClassDef_Bases();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.ClassDef#getKeywords <em>Keywords</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Keywords</em>'.
	 * @see pythonast.ClassDef#getKeywords()
	 * @see #getClassDef()
	 * @generated
	 */
	EReference getClassDef_Keywords();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.ClassDef#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.ClassDef#getBody()
	 * @see #getClassDef()
	 * @generated
	 */
	EReference getClassDef_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.ClassDef#getDecorator_list <em>Decorator list</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Decorator list</em>'.
	 * @see pythonast.ClassDef#getDecorator_list()
	 * @see #getClassDef()
	 * @generated
	 */
	EReference getClassDef_Decorator_list();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.ClassDef#getType_params <em>Type params</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Type params</em>'.
	 * @see pythonast.ClassDef#getType_params()
	 * @see #getClassDef()
	 * @generated
	 */
	EReference getClassDef_Type_params();

	/**
	 * Returns the meta object for class '{@link pythonast.Return <em>Return</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Return</em>'.
	 * @see pythonast.Return
	 * @generated
	 */
	EClass getReturn();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Return#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Return#getValue()
	 * @see #getReturn()
	 * @generated
	 */
	EReference getReturn_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.Delete <em>Delete</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Delete</em>'.
	 * @see pythonast.Delete
	 * @generated
	 */
	EClass getDelete();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Delete#getTargets <em>Targets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Targets</em>'.
	 * @see pythonast.Delete#getTargets()
	 * @see #getDelete()
	 * @generated
	 */
	EReference getDelete_Targets();

	/**
	 * Returns the meta object for class '{@link pythonast.Assign <em>Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Assign</em>'.
	 * @see pythonast.Assign
	 * @generated
	 */
	EClass getAssign();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Assign#getTargets <em>Targets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Targets</em>'.
	 * @see pythonast.Assign#getTargets()
	 * @see #getAssign()
	 * @generated
	 */
	EReference getAssign_Targets();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Assign#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Assign#getValue()
	 * @see #getAssign()
	 * @generated
	 */
	EReference getAssign_Value();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Assign#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.Assign#getType_comment()
	 * @see #getAssign()
	 * @generated
	 */
	EAttribute getAssign_Type_comment();

	/**
	 * Returns the meta object for class '{@link pythonast.TypeAlias <em>Type Alias</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Type Alias</em>'.
	 * @see pythonast.TypeAlias
	 * @generated
	 */
	EClass getTypeAlias();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.TypeAlias#getNameExpr <em>Name Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Name Expr</em>'.
	 * @see pythonast.TypeAlias#getNameExpr()
	 * @see #getTypeAlias()
	 * @generated
	 */
	EReference getTypeAlias_NameExpr();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.TypeAlias#getType_params <em>Type params</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Type params</em>'.
	 * @see pythonast.TypeAlias#getType_params()
	 * @see #getTypeAlias()
	 * @generated
	 */
	EReference getTypeAlias_Type_params();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.TypeAlias#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.TypeAlias#getValue()
	 * @see #getTypeAlias()
	 * @generated
	 */
	EReference getTypeAlias_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.AugAssign <em>Aug Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Aug Assign</em>'.
	 * @see pythonast.AugAssign
	 * @generated
	 */
	EClass getAugAssign();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AugAssign#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Target</em>'.
	 * @see pythonast.AugAssign#getTarget()
	 * @see #getAugAssign()
	 * @generated
	 */
	EReference getAugAssign_Target();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AugAssign#getOp <em>Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Op</em>'.
	 * @see pythonast.AugAssign#getOp()
	 * @see #getAugAssign()
	 * @generated
	 */
	EReference getAugAssign_Op();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AugAssign#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.AugAssign#getValue()
	 * @see #getAugAssign()
	 * @generated
	 */
	EReference getAugAssign_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.AnnAssign <em>Ann Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ann Assign</em>'.
	 * @see pythonast.AnnAssign
	 * @generated
	 */
	EClass getAnnAssign();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AnnAssign#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Target</em>'.
	 * @see pythonast.AnnAssign#getTarget()
	 * @see #getAnnAssign()
	 * @generated
	 */
	EReference getAnnAssign_Target();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AnnAssign#getAnnotation <em>Annotation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Annotation</em>'.
	 * @see pythonast.AnnAssign#getAnnotation()
	 * @see #getAnnAssign()
	 * @generated
	 */
	EReference getAnnAssign_Annotation();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AnnAssign#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.AnnAssign#getValue()
	 * @see #getAnnAssign()
	 * @generated
	 */
	EReference getAnnAssign_Value();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AnnAssign#getSimple <em>Simple</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Simple</em>'.
	 * @see pythonast.AnnAssign#getSimple()
	 * @see #getAnnAssign()
	 * @generated
	 */
	EAttribute getAnnAssign_Simple();

	/**
	 * Returns the meta object for class '{@link pythonast.For <em>For</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>For</em>'.
	 * @see pythonast.For
	 * @generated
	 */
	EClass getFor();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.For#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Target</em>'.
	 * @see pythonast.For#getTarget()
	 * @see #getFor()
	 * @generated
	 */
	EReference getFor_Target();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.For#getIter <em>Iter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Iter</em>'.
	 * @see pythonast.For#getIter()
	 * @see #getFor()
	 * @generated
	 */
	EReference getFor_Iter();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.For#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.For#getBody()
	 * @see #getFor()
	 * @generated
	 */
	EReference getFor_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.For#getOrelse <em>Orelse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Orelse</em>'.
	 * @see pythonast.For#getOrelse()
	 * @see #getFor()
	 * @generated
	 */
	EReference getFor_Orelse();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.For#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.For#getType_comment()
	 * @see #getFor()
	 * @generated
	 */
	EAttribute getFor_Type_comment();

	/**
	 * Returns the meta object for class '{@link pythonast.AsyncFor <em>Async For</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Async For</em>'.
	 * @see pythonast.AsyncFor
	 * @generated
	 */
	EClass getAsyncFor();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AsyncFor#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Target</em>'.
	 * @see pythonast.AsyncFor#getTarget()
	 * @see #getAsyncFor()
	 * @generated
	 */
	EReference getAsyncFor_Target();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.AsyncFor#getIter <em>Iter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Iter</em>'.
	 * @see pythonast.AsyncFor#getIter()
	 * @see #getAsyncFor()
	 * @generated
	 */
	EReference getAsyncFor_Iter();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.AsyncFor#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.AsyncFor#getBody()
	 * @see #getAsyncFor()
	 * @generated
	 */
	EReference getAsyncFor_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.AsyncFor#getOrelse <em>Orelse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Orelse</em>'.
	 * @see pythonast.AsyncFor#getOrelse()
	 * @see #getAsyncFor()
	 * @generated
	 */
	EReference getAsyncFor_Orelse();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AsyncFor#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.AsyncFor#getType_comment()
	 * @see #getAsyncFor()
	 * @generated
	 */
	EAttribute getAsyncFor_Type_comment();

	/**
	 * Returns the meta object for class '{@link pythonast.While <em>While</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>While</em>'.
	 * @see pythonast.While
	 * @generated
	 */
	EClass getWhile();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.While#getTest <em>Test</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Test</em>'.
	 * @see pythonast.While#getTest()
	 * @see #getWhile()
	 * @generated
	 */
	EReference getWhile_Test();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.While#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.While#getBody()
	 * @see #getWhile()
	 * @generated
	 */
	EReference getWhile_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.While#getOrelse <em>Orelse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Orelse</em>'.
	 * @see pythonast.While#getOrelse()
	 * @see #getWhile()
	 * @generated
	 */
	EReference getWhile_Orelse();

	/**
	 * Returns the meta object for class '{@link pythonast.If <em>If</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>If</em>'.
	 * @see pythonast.If
	 * @generated
	 */
	EClass getIf();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.If#getTest <em>Test</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Test</em>'.
	 * @see pythonast.If#getTest()
	 * @see #getIf()
	 * @generated
	 */
	EReference getIf_Test();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.If#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.If#getBody()
	 * @see #getIf()
	 * @generated
	 */
	EReference getIf_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.If#getOrelse <em>Orelse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Orelse</em>'.
	 * @see pythonast.If#getOrelse()
	 * @see #getIf()
	 * @generated
	 */
	EReference getIf_Orelse();

	/**
	 * Returns the meta object for class '{@link pythonast.With <em>With</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>With</em>'.
	 * @see pythonast.With
	 * @generated
	 */
	EClass getWith();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.With#getItems <em>Items</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Items</em>'.
	 * @see pythonast.With#getItems()
	 * @see #getWith()
	 * @generated
	 */
	EReference getWith_Items();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.With#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.With#getBody()
	 * @see #getWith()
	 * @generated
	 */
	EReference getWith_Body();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.With#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.With#getType_comment()
	 * @see #getWith()
	 * @generated
	 */
	EAttribute getWith_Type_comment();

	/**
	 * Returns the meta object for class '{@link pythonast.AsyncWith <em>Async With</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Async With</em>'.
	 * @see pythonast.AsyncWith
	 * @generated
	 */
	EClass getAsyncWith();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.AsyncWith#getItems <em>Items</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Items</em>'.
	 * @see pythonast.AsyncWith#getItems()
	 * @see #getAsyncWith()
	 * @generated
	 */
	EReference getAsyncWith_Items();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.AsyncWith#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.AsyncWith#getBody()
	 * @see #getAsyncWith()
	 * @generated
	 */
	EReference getAsyncWith_Body();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.AsyncWith#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.AsyncWith#getType_comment()
	 * @see #getAsyncWith()
	 * @generated
	 */
	EAttribute getAsyncWith_Type_comment();

	/**
	 * Returns the meta object for class '{@link pythonast.Match <em>Match</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match</em>'.
	 * @see pythonast.Match
	 * @generated
	 */
	EClass getMatch();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Match#getSubject <em>Subject</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Subject</em>'.
	 * @see pythonast.Match#getSubject()
	 * @see #getMatch()
	 * @generated
	 */
	EReference getMatch_Subject();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Match#getCases <em>Cases</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Cases</em>'.
	 * @see pythonast.Match#getCases()
	 * @see #getMatch()
	 * @generated
	 */
	EReference getMatch_Cases();

	/**
	 * Returns the meta object for class '{@link pythonast.Raise <em>Raise</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Raise</em>'.
	 * @see pythonast.Raise
	 * @generated
	 */
	EClass getRaise();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Raise#getExc <em>Exc</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Exc</em>'.
	 * @see pythonast.Raise#getExc()
	 * @see #getRaise()
	 * @generated
	 */
	EReference getRaise_Exc();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Raise#getCause <em>Cause</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Cause</em>'.
	 * @see pythonast.Raise#getCause()
	 * @see #getRaise()
	 * @generated
	 */
	EReference getRaise_Cause();

	/**
	 * Returns the meta object for class '{@link pythonast.Try <em>Try</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Try</em>'.
	 * @see pythonast.Try
	 * @generated
	 */
	EClass getTry();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Try#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.Try#getBody()
	 * @see #getTry()
	 * @generated
	 */
	EReference getTry_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Try#getHandlers <em>Handlers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Handlers</em>'.
	 * @see pythonast.Try#getHandlers()
	 * @see #getTry()
	 * @generated
	 */
	EReference getTry_Handlers();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Try#getOrelse <em>Orelse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Orelse</em>'.
	 * @see pythonast.Try#getOrelse()
	 * @see #getTry()
	 * @generated
	 */
	EReference getTry_Orelse();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Try#getFinalbody <em>Finalbody</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Finalbody</em>'.
	 * @see pythonast.Try#getFinalbody()
	 * @see #getTry()
	 * @generated
	 */
	EReference getTry_Finalbody();

	/**
	 * Returns the meta object for class '{@link pythonast.TryStar <em>Try Star</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Try Star</em>'.
	 * @see pythonast.TryStar
	 * @generated
	 */
	EClass getTryStar();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.TryStar#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.TryStar#getBody()
	 * @see #getTryStar()
	 * @generated
	 */
	EReference getTryStar_Body();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.TryStar#getHandlers <em>Handlers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Handlers</em>'.
	 * @see pythonast.TryStar#getHandlers()
	 * @see #getTryStar()
	 * @generated
	 */
	EReference getTryStar_Handlers();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.TryStar#getOrelse <em>Orelse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Orelse</em>'.
	 * @see pythonast.TryStar#getOrelse()
	 * @see #getTryStar()
	 * @generated
	 */
	EReference getTryStar_Orelse();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.TryStar#getFinalbody <em>Finalbody</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Finalbody</em>'.
	 * @see pythonast.TryStar#getFinalbody()
	 * @see #getTryStar()
	 * @generated
	 */
	EReference getTryStar_Finalbody();

	/**
	 * Returns the meta object for class '{@link pythonast.Assert <em>Assert</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Assert</em>'.
	 * @see pythonast.Assert
	 * @generated
	 */
	EClass getAssert();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Assert#getTest <em>Test</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Test</em>'.
	 * @see pythonast.Assert#getTest()
	 * @see #getAssert()
	 * @generated
	 */
	EReference getAssert_Test();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Assert#getMsg <em>Msg</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Msg</em>'.
	 * @see pythonast.Assert#getMsg()
	 * @see #getAssert()
	 * @generated
	 */
	EReference getAssert_Msg();

	/**
	 * Returns the meta object for class '{@link pythonast.Import <em>Import</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Import</em>'.
	 * @see pythonast.Import
	 * @generated
	 */
	EClass getImport();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Import#getNames <em>Names</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Names</em>'.
	 * @see pythonast.Import#getNames()
	 * @see #getImport()
	 * @generated
	 */
	EReference getImport_Names();

	/**
	 * Returns the meta object for class '{@link pythonast.ImportFrom <em>Import From</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Import From</em>'.
	 * @see pythonast.ImportFrom
	 * @generated
	 */
	EClass getImportFrom();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.ImportFrom#getModule <em>Module</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Module</em>'.
	 * @see pythonast.ImportFrom#getModule()
	 * @see #getImportFrom()
	 * @generated
	 */
	EAttribute getImportFrom_Module();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.ImportFrom#getNames <em>Names</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Names</em>'.
	 * @see pythonast.ImportFrom#getNames()
	 * @see #getImportFrom()
	 * @generated
	 */
	EReference getImportFrom_Names();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.ImportFrom#getLevel <em>Level</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Level</em>'.
	 * @see pythonast.ImportFrom#getLevel()
	 * @see #getImportFrom()
	 * @generated
	 */
	EAttribute getImportFrom_Level();

	/**
	 * Returns the meta object for class '{@link pythonast.Global <em>Global</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Global</em>'.
	 * @see pythonast.Global
	 * @generated
	 */
	EClass getGlobal();

	/**
	 * Returns the meta object for the attribute list '{@link pythonast.Global#getNames <em>Names</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Names</em>'.
	 * @see pythonast.Global#getNames()
	 * @see #getGlobal()
	 * @generated
	 */
	EAttribute getGlobal_Names();

	/**
	 * Returns the meta object for class '{@link pythonast.Nonlocal <em>Nonlocal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Nonlocal</em>'.
	 * @see pythonast.Nonlocal
	 * @generated
	 */
	EClass getNonlocal();

	/**
	 * Returns the meta object for the attribute list '{@link pythonast.Nonlocal#getNames <em>Names</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Names</em>'.
	 * @see pythonast.Nonlocal#getNames()
	 * @see #getNonlocal()
	 * @generated
	 */
	EAttribute getNonlocal_Names();

	/**
	 * Returns the meta object for class '{@link pythonast.Expr <em>Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expr</em>'.
	 * @see pythonast.Expr
	 * @generated
	 */
	EClass getExpr();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Expr#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Expr#getValue()
	 * @see #getExpr()
	 * @generated
	 */
	EReference getExpr_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.Pass <em>Pass</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pass</em>'.
	 * @see pythonast.Pass
	 * @generated
	 */
	EClass getPass();

	/**
	 * Returns the meta object for class '{@link pythonast.Break <em>Break</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Break</em>'.
	 * @see pythonast.Break
	 * @generated
	 */
	EClass getBreak();

	/**
	 * Returns the meta object for class '{@link pythonast.Continue <em>Continue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Continue</em>'.
	 * @see pythonast.Continue
	 * @generated
	 */
	EClass getContinue();

	/**
	 * Returns the meta object for class '{@link pythonast.BoolOp <em>Bool Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bool Op</em>'.
	 * @see pythonast.BoolOp
	 * @generated
	 */
	EClass getBoolOp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.BoolOp#getOp <em>Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Op</em>'.
	 * @see pythonast.BoolOp#getOp()
	 * @see #getBoolOp()
	 * @generated
	 */
	EReference getBoolOp_Op();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.BoolOp#getValues <em>Values</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Values</em>'.
	 * @see pythonast.BoolOp#getValues()
	 * @see #getBoolOp()
	 * @generated
	 */
	EReference getBoolOp_Values();

	/**
	 * Returns the meta object for class '{@link pythonast.NamedExpr <em>Named Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Named Expr</em>'.
	 * @see pythonast.NamedExpr
	 * @generated
	 */
	EClass getNamedExpr();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.NamedExpr#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Target</em>'.
	 * @see pythonast.NamedExpr#getTarget()
	 * @see #getNamedExpr()
	 * @generated
	 */
	EReference getNamedExpr_Target();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.NamedExpr#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.NamedExpr#getValue()
	 * @see #getNamedExpr()
	 * @generated
	 */
	EReference getNamedExpr_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.BinOp <em>Bin Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bin Op</em>'.
	 * @see pythonast.BinOp
	 * @generated
	 */
	EClass getBinOp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.BinOp#getLeft <em>Left</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Left</em>'.
	 * @see pythonast.BinOp#getLeft()
	 * @see #getBinOp()
	 * @generated
	 */
	EReference getBinOp_Left();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.BinOp#getOp <em>Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Op</em>'.
	 * @see pythonast.BinOp#getOp()
	 * @see #getBinOp()
	 * @generated
	 */
	EReference getBinOp_Op();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.BinOp#getRight <em>Right</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Right</em>'.
	 * @see pythonast.BinOp#getRight()
	 * @see #getBinOp()
	 * @generated
	 */
	EReference getBinOp_Right();

	/**
	 * Returns the meta object for class '{@link pythonast.UnaryOp <em>Unary Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Unary Op</em>'.
	 * @see pythonast.UnaryOp
	 * @generated
	 */
	EClass getUnaryOp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.UnaryOp#getOp <em>Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Op</em>'.
	 * @see pythonast.UnaryOp#getOp()
	 * @see #getUnaryOp()
	 * @generated
	 */
	EReference getUnaryOp_Op();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.UnaryOp#getOperand <em>Operand</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Operand</em>'.
	 * @see pythonast.UnaryOp#getOperand()
	 * @see #getUnaryOp()
	 * @generated
	 */
	EReference getUnaryOp_Operand();

	/**
	 * Returns the meta object for class '{@link pythonast.Lambda <em>Lambda</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lambda</em>'.
	 * @see pythonast.Lambda
	 * @generated
	 */
	EClass getLambda();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Lambda#getArgs <em>Args</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Args</em>'.
	 * @see pythonast.Lambda#getArgs()
	 * @see #getLambda()
	 * @generated
	 */
	EReference getLambda_Args();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Lambda#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Body</em>'.
	 * @see pythonast.Lambda#getBody()
	 * @see #getLambda()
	 * @generated
	 */
	EReference getLambda_Body();

	/**
	 * Returns the meta object for class '{@link pythonast.IfExp <em>If Exp</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>If Exp</em>'.
	 * @see pythonast.IfExp
	 * @generated
	 */
	EClass getIfExp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.IfExp#getTest <em>Test</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Test</em>'.
	 * @see pythonast.IfExp#getTest()
	 * @see #getIfExp()
	 * @generated
	 */
	EReference getIfExp_Test();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.IfExp#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Body</em>'.
	 * @see pythonast.IfExp#getBody()
	 * @see #getIfExp()
	 * @generated
	 */
	EReference getIfExp_Body();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.IfExp#getOrelse <em>Orelse</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Orelse</em>'.
	 * @see pythonast.IfExp#getOrelse()
	 * @see #getIfExp()
	 * @generated
	 */
	EReference getIfExp_Orelse();

	/**
	 * Returns the meta object for class '{@link pythonast.Dict <em>Dict</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Dict</em>'.
	 * @see pythonast.Dict
	 * @generated
	 */
	EClass getDict();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Dict#getKeys <em>Keys</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Keys</em>'.
	 * @see pythonast.Dict#getKeys()
	 * @see #getDict()
	 * @generated
	 */
	EReference getDict_Keys();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Dict#getValues <em>Values</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Values</em>'.
	 * @see pythonast.Dict#getValues()
	 * @see #getDict()
	 * @generated
	 */
	EReference getDict_Values();

	/**
	 * Returns the meta object for class '{@link pythonast.Set <em>Set</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Set</em>'.
	 * @see pythonast.Set
	 * @generated
	 */
	EClass getSet();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Set#getElts <em>Elts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Elts</em>'.
	 * @see pythonast.Set#getElts()
	 * @see #getSet()
	 * @generated
	 */
	EReference getSet_Elts();

	/**
	 * Returns the meta object for class '{@link pythonast.ListComp <em>List Comp</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>List Comp</em>'.
	 * @see pythonast.ListComp
	 * @generated
	 */
	EClass getListComp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.ListComp#getElt <em>Elt</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Elt</em>'.
	 * @see pythonast.ListComp#getElt()
	 * @see #getListComp()
	 * @generated
	 */
	EReference getListComp_Elt();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.ListComp#getGenerators <em>Generators</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Generators</em>'.
	 * @see pythonast.ListComp#getGenerators()
	 * @see #getListComp()
	 * @generated
	 */
	EReference getListComp_Generators();

	/**
	 * Returns the meta object for class '{@link pythonast.SetComp <em>Set Comp</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Set Comp</em>'.
	 * @see pythonast.SetComp
	 * @generated
	 */
	EClass getSetComp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.SetComp#getElt <em>Elt</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Elt</em>'.
	 * @see pythonast.SetComp#getElt()
	 * @see #getSetComp()
	 * @generated
	 */
	EReference getSetComp_Elt();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.SetComp#getGenerators <em>Generators</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Generators</em>'.
	 * @see pythonast.SetComp#getGenerators()
	 * @see #getSetComp()
	 * @generated
	 */
	EReference getSetComp_Generators();

	/**
	 * Returns the meta object for class '{@link pythonast.DictComp <em>Dict Comp</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Dict Comp</em>'.
	 * @see pythonast.DictComp
	 * @generated
	 */
	EClass getDictComp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.DictComp#getKey <em>Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Key</em>'.
	 * @see pythonast.DictComp#getKey()
	 * @see #getDictComp()
	 * @generated
	 */
	EReference getDictComp_Key();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.DictComp#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.DictComp#getValue()
	 * @see #getDictComp()
	 * @generated
	 */
	EReference getDictComp_Value();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.DictComp#getGenerators <em>Generators</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Generators</em>'.
	 * @see pythonast.DictComp#getGenerators()
	 * @see #getDictComp()
	 * @generated
	 */
	EReference getDictComp_Generators();

	/**
	 * Returns the meta object for class '{@link pythonast.GeneratorExp <em>Generator Exp</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Generator Exp</em>'.
	 * @see pythonast.GeneratorExp
	 * @generated
	 */
	EClass getGeneratorExp();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.GeneratorExp#getElt <em>Elt</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Elt</em>'.
	 * @see pythonast.GeneratorExp#getElt()
	 * @see #getGeneratorExp()
	 * @generated
	 */
	EReference getGeneratorExp_Elt();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.GeneratorExp#getGenerators <em>Generators</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Generators</em>'.
	 * @see pythonast.GeneratorExp#getGenerators()
	 * @see #getGeneratorExp()
	 * @generated
	 */
	EReference getGeneratorExp_Generators();

	/**
	 * Returns the meta object for class '{@link pythonast.Await <em>Await</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Await</em>'.
	 * @see pythonast.Await
	 * @generated
	 */
	EClass getAwait();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Await#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Await#getValue()
	 * @see #getAwait()
	 * @generated
	 */
	EReference getAwait_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.Yield <em>Yield</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Yield</em>'.
	 * @see pythonast.Yield
	 * @generated
	 */
	EClass getYield();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Yield#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Yield#getValue()
	 * @see #getYield()
	 * @generated
	 */
	EReference getYield_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.YieldFrom <em>Yield From</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Yield From</em>'.
	 * @see pythonast.YieldFrom
	 * @generated
	 */
	EClass getYieldFrom();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.YieldFrom#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.YieldFrom#getValue()
	 * @see #getYieldFrom()
	 * @generated
	 */
	EReference getYieldFrom_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.Compare <em>Compare</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Compare</em>'.
	 * @see pythonast.Compare
	 * @generated
	 */
	EClass getCompare();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Compare#getLeft <em>Left</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Left</em>'.
	 * @see pythonast.Compare#getLeft()
	 * @see #getCompare()
	 * @generated
	 */
	EReference getCompare_Left();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Compare#getOps <em>Ops</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ops</em>'.
	 * @see pythonast.Compare#getOps()
	 * @see #getCompare()
	 * @generated
	 */
	EReference getCompare_Ops();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Compare#getComparators <em>Comparators</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Comparators</em>'.
	 * @see pythonast.Compare#getComparators()
	 * @see #getCompare()
	 * @generated
	 */
	EReference getCompare_Comparators();

	/**
	 * Returns the meta object for class '{@link pythonast.Call <em>Call</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Call</em>'.
	 * @see pythonast.Call
	 * @generated
	 */
	EClass getCall();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Call#getFunc <em>Func</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Func</em>'.
	 * @see pythonast.Call#getFunc()
	 * @see #getCall()
	 * @generated
	 */
	EReference getCall_Func();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Call#getArgs <em>Args</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Args</em>'.
	 * @see pythonast.Call#getArgs()
	 * @see #getCall()
	 * @generated
	 */
	EReference getCall_Args();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Call#getKeywords <em>Keywords</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Keywords</em>'.
	 * @see pythonast.Call#getKeywords()
	 * @see #getCall()
	 * @generated
	 */
	EReference getCall_Keywords();

	/**
	 * Returns the meta object for class '{@link pythonast.FormattedValue <em>Formatted Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Formatted Value</em>'.
	 * @see pythonast.FormattedValue
	 * @generated
	 */
	EClass getFormattedValue();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.FormattedValue#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.FormattedValue#getValue()
	 * @see #getFormattedValue()
	 * @generated
	 */
	EReference getFormattedValue_Value();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.FormattedValue#getConversion <em>Conversion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Conversion</em>'.
	 * @see pythonast.FormattedValue#getConversion()
	 * @see #getFormattedValue()
	 * @generated
	 */
	EAttribute getFormattedValue_Conversion();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.FormattedValue#getFormat_spec <em>Format spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Format spec</em>'.
	 * @see pythonast.FormattedValue#getFormat_spec()
	 * @see #getFormattedValue()
	 * @generated
	 */
	EReference getFormattedValue_Format_spec();

	/**
	 * Returns the meta object for class '{@link pythonast.Interpolation <em>Interpolation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Interpolation</em>'.
	 * @see pythonast.Interpolation
	 * @generated
	 */
	EClass getInterpolation();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Interpolation#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Interpolation#getValue()
	 * @see #getInterpolation()
	 * @generated
	 */
	EReference getInterpolation_Value();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Interpolation#getStr <em>Str</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Str</em>'.
	 * @see pythonast.Interpolation#getStr()
	 * @see #getInterpolation()
	 * @generated
	 */
	EAttribute getInterpolation_Str();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Interpolation#getConversion <em>Conversion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Conversion</em>'.
	 * @see pythonast.Interpolation#getConversion()
	 * @see #getInterpolation()
	 * @generated
	 */
	EAttribute getInterpolation_Conversion();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Interpolation#getFormat_spec <em>Format spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Format spec</em>'.
	 * @see pythonast.Interpolation#getFormat_spec()
	 * @see #getInterpolation()
	 * @generated
	 */
	EReference getInterpolation_Format_spec();

	/**
	 * Returns the meta object for class '{@link pythonast.JoinedStr <em>Joined Str</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Joined Str</em>'.
	 * @see pythonast.JoinedStr
	 * @generated
	 */
	EClass getJoinedStr();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.JoinedStr#getValues <em>Values</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Values</em>'.
	 * @see pythonast.JoinedStr#getValues()
	 * @see #getJoinedStr()
	 * @generated
	 */
	EReference getJoinedStr_Values();

	/**
	 * Returns the meta object for class '{@link pythonast.TemplateStr <em>Template Str</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Template Str</em>'.
	 * @see pythonast.TemplateStr
	 * @generated
	 */
	EClass getTemplateStr();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.TemplateStr#getValues <em>Values</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Values</em>'.
	 * @see pythonast.TemplateStr#getValues()
	 * @see #getTemplateStr()
	 * @generated
	 */
	EReference getTemplateStr_Values();

	/**
	 * Returns the meta object for class '{@link pythonast.Constant <em>Constant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Constant</em>'.
	 * @see pythonast.Constant
	 * @generated
	 */
	EClass getConstant();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Constant#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see pythonast.Constant#getValue()
	 * @see #getConstant()
	 * @generated
	 */
	EAttribute getConstant_Value();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Constant#getKind <em>Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kind</em>'.
	 * @see pythonast.Constant#getKind()
	 * @see #getConstant()
	 * @generated
	 */
	EAttribute getConstant_Kind();

	/**
	 * Returns the meta object for class '{@link pythonast.Attribute <em>Attribute</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Attribute</em>'.
	 * @see pythonast.Attribute
	 * @generated
	 */
	EClass getAttribute();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Attribute#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Attribute#getValue()
	 * @see #getAttribute()
	 * @generated
	 */
	EReference getAttribute_Value();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Attribute#getAttr <em>Attr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Attr</em>'.
	 * @see pythonast.Attribute#getAttr()
	 * @see #getAttribute()
	 * @generated
	 */
	EAttribute getAttribute_Attr();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Attribute#getCtx <em>Ctx</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Ctx</em>'.
	 * @see pythonast.Attribute#getCtx()
	 * @see #getAttribute()
	 * @generated
	 */
	EReference getAttribute_Ctx();

	/**
	 * Returns the meta object for class '{@link pythonast.Subscript <em>Subscript</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Subscript</em>'.
	 * @see pythonast.Subscript
	 * @generated
	 */
	EClass getSubscript();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Subscript#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Subscript#getValue()
	 * @see #getSubscript()
	 * @generated
	 */
	EReference getSubscript_Value();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Subscript#getSlice <em>Slice</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Slice</em>'.
	 * @see pythonast.Subscript#getSlice()
	 * @see #getSubscript()
	 * @generated
	 */
	EReference getSubscript_Slice();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Subscript#getCtx <em>Ctx</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Ctx</em>'.
	 * @see pythonast.Subscript#getCtx()
	 * @see #getSubscript()
	 * @generated
	 */
	EReference getSubscript_Ctx();

	/**
	 * Returns the meta object for class '{@link pythonast.Starred <em>Starred</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Starred</em>'.
	 * @see pythonast.Starred
	 * @generated
	 */
	EClass getStarred();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Starred#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Starred#getValue()
	 * @see #getStarred()
	 * @generated
	 */
	EReference getStarred_Value();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Starred#getCtx <em>Ctx</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Ctx</em>'.
	 * @see pythonast.Starred#getCtx()
	 * @see #getStarred()
	 * @generated
	 */
	EReference getStarred_Ctx();

	/**
	 * Returns the meta object for class '{@link pythonast.Name <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Name</em>'.
	 * @see pythonast.Name
	 * @generated
	 */
	EClass getName_();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Name#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see pythonast.Name#getId()
	 * @see #getName_()
	 * @generated
	 */
	EAttribute getName_Id();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Name#getCtx <em>Ctx</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Ctx</em>'.
	 * @see pythonast.Name#getCtx()
	 * @see #getName_()
	 * @generated
	 */
	EReference getName_Ctx();

	/**
	 * Returns the meta object for class '{@link pythonast.List <em>List</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>List</em>'.
	 * @see pythonast.List
	 * @generated
	 */
	EClass getList();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.List#getElts <em>Elts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Elts</em>'.
	 * @see pythonast.List#getElts()
	 * @see #getList()
	 * @generated
	 */
	EReference getList_Elts();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.List#getCtx <em>Ctx</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Ctx</em>'.
	 * @see pythonast.List#getCtx()
	 * @see #getList()
	 * @generated
	 */
	EReference getList_Ctx();

	/**
	 * Returns the meta object for class '{@link pythonast.Tuple <em>Tuple</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Tuple</em>'.
	 * @see pythonast.Tuple
	 * @generated
	 */
	EClass getTuple();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Tuple#getElts <em>Elts</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Elts</em>'.
	 * @see pythonast.Tuple#getElts()
	 * @see #getTuple()
	 * @generated
	 */
	EReference getTuple_Elts();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Tuple#getCtx <em>Ctx</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Ctx</em>'.
	 * @see pythonast.Tuple#getCtx()
	 * @see #getTuple()
	 * @generated
	 */
	EReference getTuple_Ctx();

	/**
	 * Returns the meta object for class '{@link pythonast.Slice <em>Slice</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Slice</em>'.
	 * @see pythonast.Slice
	 * @generated
	 */
	EClass getSlice();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Slice#getLower <em>Lower</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Lower</em>'.
	 * @see pythonast.Slice#getLower()
	 * @see #getSlice()
	 * @generated
	 */
	EReference getSlice_Lower();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Slice#getUpper <em>Upper</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Upper</em>'.
	 * @see pythonast.Slice#getUpper()
	 * @see #getSlice()
	 * @generated
	 */
	EReference getSlice_Upper();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Slice#getStep <em>Step</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Step</em>'.
	 * @see pythonast.Slice#getStep()
	 * @see #getSlice()
	 * @generated
	 */
	EReference getSlice_Step();

	/**
	 * Returns the meta object for class '{@link pythonast.Load <em>Load</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Load</em>'.
	 * @see pythonast.Load
	 * @generated
	 */
	EClass getLoad();

	/**
	 * Returns the meta object for class '{@link pythonast.Store <em>Store</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Store</em>'.
	 * @see pythonast.Store
	 * @generated
	 */
	EClass getStore();

	/**
	 * Returns the meta object for class '{@link pythonast.Del <em>Del</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Del</em>'.
	 * @see pythonast.Del
	 * @generated
	 */
	EClass getDel();

	/**
	 * Returns the meta object for class '{@link pythonast.And <em>And</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>And</em>'.
	 * @see pythonast.And
	 * @generated
	 */
	EClass getAnd();

	/**
	 * Returns the meta object for class '{@link pythonast.Or <em>Or</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Or</em>'.
	 * @see pythonast.Or
	 * @generated
	 */
	EClass getOr();

	/**
	 * Returns the meta object for class '{@link pythonast.Add <em>Add</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Add</em>'.
	 * @see pythonast.Add
	 * @generated
	 */
	EClass getAdd();

	/**
	 * Returns the meta object for class '{@link pythonast.Sub <em>Sub</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sub</em>'.
	 * @see pythonast.Sub
	 * @generated
	 */
	EClass getSub();

	/**
	 * Returns the meta object for class '{@link pythonast.Mult <em>Mult</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mult</em>'.
	 * @see pythonast.Mult
	 * @generated
	 */
	EClass getMult();

	/**
	 * Returns the meta object for class '{@link pythonast.MatMult <em>Mat Mult</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mat Mult</em>'.
	 * @see pythonast.MatMult
	 * @generated
	 */
	EClass getMatMult();

	/**
	 * Returns the meta object for class '{@link pythonast.Div <em>Div</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Div</em>'.
	 * @see pythonast.Div
	 * @generated
	 */
	EClass getDiv();

	/**
	 * Returns the meta object for class '{@link pythonast.ModOp <em>Mod Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mod Op</em>'.
	 * @see pythonast.ModOp
	 * @generated
	 */
	EClass getModOp();

	/**
	 * Returns the meta object for class '{@link pythonast.Pow <em>Pow</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Pow</em>'.
	 * @see pythonast.Pow
	 * @generated
	 */
	EClass getPow();

	/**
	 * Returns the meta object for class '{@link pythonast.LShift <em>LShift</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>LShift</em>'.
	 * @see pythonast.LShift
	 * @generated
	 */
	EClass getLShift();

	/**
	 * Returns the meta object for class '{@link pythonast.RShift <em>RShift</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>RShift</em>'.
	 * @see pythonast.RShift
	 * @generated
	 */
	EClass getRShift();

	/**
	 * Returns the meta object for class '{@link pythonast.BitOr <em>Bit Or</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bit Or</em>'.
	 * @see pythonast.BitOr
	 * @generated
	 */
	EClass getBitOr();

	/**
	 * Returns the meta object for class '{@link pythonast.BitXor <em>Bit Xor</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bit Xor</em>'.
	 * @see pythonast.BitXor
	 * @generated
	 */
	EClass getBitXor();

	/**
	 * Returns the meta object for class '{@link pythonast.BitAnd <em>Bit And</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Bit And</em>'.
	 * @see pythonast.BitAnd
	 * @generated
	 */
	EClass getBitAnd();

	/**
	 * Returns the meta object for class '{@link pythonast.FloorDiv <em>Floor Div</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Floor Div</em>'.
	 * @see pythonast.FloorDiv
	 * @generated
	 */
	EClass getFloorDiv();

	/**
	 * Returns the meta object for class '{@link pythonast.Invert <em>Invert</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Invert</em>'.
	 * @see pythonast.Invert
	 * @generated
	 */
	EClass getInvert();

	/**
	 * Returns the meta object for class '{@link pythonast.Not <em>Not</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Not</em>'.
	 * @see pythonast.Not
	 * @generated
	 */
	EClass getNot();

	/**
	 * Returns the meta object for class '{@link pythonast.UAdd <em>UAdd</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>UAdd</em>'.
	 * @see pythonast.UAdd
	 * @generated
	 */
	EClass getUAdd();

	/**
	 * Returns the meta object for class '{@link pythonast.USub <em>USub</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>USub</em>'.
	 * @see pythonast.USub
	 * @generated
	 */
	EClass getUSub();

	/**
	 * Returns the meta object for class '{@link pythonast.Eq <em>Eq</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Eq</em>'.
	 * @see pythonast.Eq
	 * @generated
	 */
	EClass getEq();

	/**
	 * Returns the meta object for class '{@link pythonast.NotEq <em>Not Eq</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Not Eq</em>'.
	 * @see pythonast.NotEq
	 * @generated
	 */
	EClass getNotEq();

	/**
	 * Returns the meta object for class '{@link pythonast.Lt <em>Lt</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lt</em>'.
	 * @see pythonast.Lt
	 * @generated
	 */
	EClass getLt();

	/**
	 * Returns the meta object for class '{@link pythonast.LtE <em>Lt E</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lt E</em>'.
	 * @see pythonast.LtE
	 * @generated
	 */
	EClass getLtE();

	/**
	 * Returns the meta object for class '{@link pythonast.Gt <em>Gt</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Gt</em>'.
	 * @see pythonast.Gt
	 * @generated
	 */
	EClass getGt();

	/**
	 * Returns the meta object for class '{@link pythonast.GtE <em>Gt E</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Gt E</em>'.
	 * @see pythonast.GtE
	 * @generated
	 */
	EClass getGtE();

	/**
	 * Returns the meta object for class '{@link pythonast.Is <em>Is</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Is</em>'.
	 * @see pythonast.Is
	 * @generated
	 */
	EClass getIs();

	/**
	 * Returns the meta object for class '{@link pythonast.IsNot <em>Is Not</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Is Not</em>'.
	 * @see pythonast.IsNot
	 * @generated
	 */
	EClass getIsNot();

	/**
	 * Returns the meta object for class '{@link pythonast.In <em>In</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>In</em>'.
	 * @see pythonast.In
	 * @generated
	 */
	EClass getIn();

	/**
	 * Returns the meta object for class '{@link pythonast.NotIn <em>Not In</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Not In</em>'.
	 * @see pythonast.NotIn
	 * @generated
	 */
	EClass getNotIn();

	/**
	 * Returns the meta object for class '{@link pythonast.Comprehension <em>Comprehension</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Comprehension</em>'.
	 * @see pythonast.Comprehension
	 * @generated
	 */
	EClass getComprehension();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Comprehension#getTarget <em>Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Target</em>'.
	 * @see pythonast.Comprehension#getTarget()
	 * @see #getComprehension()
	 * @generated
	 */
	EReference getComprehension_Target();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Comprehension#getIter <em>Iter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Iter</em>'.
	 * @see pythonast.Comprehension#getIter()
	 * @see #getComprehension()
	 * @generated
	 */
	EReference getComprehension_Iter();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Comprehension#getIfs <em>Ifs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ifs</em>'.
	 * @see pythonast.Comprehension#getIfs()
	 * @see #getComprehension()
	 * @generated
	 */
	EReference getComprehension_Ifs();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Comprehension#getIs_async <em>Is async</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Is async</em>'.
	 * @see pythonast.Comprehension#getIs_async()
	 * @see #getComprehension()
	 * @generated
	 */
	EAttribute getComprehension_Is_async();

	/**
	 * Returns the meta object for class '{@link pythonast.Excepthandler <em>Excepthandler</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Excepthandler</em>'.
	 * @see pythonast.Excepthandler
	 * @generated
	 */
	EClass getExcepthandler();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Excepthandler#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Type</em>'.
	 * @see pythonast.Excepthandler#getType()
	 * @see #getExcepthandler()
	 * @generated
	 */
	EReference getExcepthandler_Type();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Excepthandler#getAlias <em>Alias</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Alias</em>'.
	 * @see pythonast.Excepthandler#getAlias()
	 * @see #getExcepthandler()
	 * @generated
	 */
	EAttribute getExcepthandler_Alias();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Excepthandler#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.Excepthandler#getBody()
	 * @see #getExcepthandler()
	 * @generated
	 */
	EReference getExcepthandler_Body();

	/**
	 * Returns the meta object for class '{@link pythonast.Arguments <em>Arguments</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Arguments</em>'.
	 * @see pythonast.Arguments
	 * @generated
	 */
	EClass getArguments();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Arguments#getPosonlyargs <em>Posonlyargs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Posonlyargs</em>'.
	 * @see pythonast.Arguments#getPosonlyargs()
	 * @see #getArguments()
	 * @generated
	 */
	EReference getArguments_Posonlyargs();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Arguments#getArgs <em>Args</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Args</em>'.
	 * @see pythonast.Arguments#getArgs()
	 * @see #getArguments()
	 * @generated
	 */
	EReference getArguments_Args();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Arguments#getVararg <em>Vararg</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Vararg</em>'.
	 * @see pythonast.Arguments#getVararg()
	 * @see #getArguments()
	 * @generated
	 */
	EReference getArguments_Vararg();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Arguments#getKwonlyargs <em>Kwonlyargs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Kwonlyargs</em>'.
	 * @see pythonast.Arguments#getKwonlyargs()
	 * @see #getArguments()
	 * @generated
	 */
	EReference getArguments_Kwonlyargs();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Arguments#getKw_defaults <em>Kw defaults</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Kw defaults</em>'.
	 * @see pythonast.Arguments#getKw_defaults()
	 * @see #getArguments()
	 * @generated
	 */
	EReference getArguments_Kw_defaults();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Arguments#getKwarg <em>Kwarg</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Kwarg</em>'.
	 * @see pythonast.Arguments#getKwarg()
	 * @see #getArguments()
	 * @generated
	 */
	EReference getArguments_Kwarg();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.Arguments#getDefaults <em>Defaults</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Defaults</em>'.
	 * @see pythonast.Arguments#getDefaults()
	 * @see #getArguments()
	 * @generated
	 */
	EReference getArguments_Defaults();

	/**
	 * Returns the meta object for class '{@link pythonast.Arg <em>Arg</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Arg</em>'.
	 * @see pythonast.Arg
	 * @generated
	 */
	EClass getArg();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Arg#getArg <em>Arg</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Arg</em>'.
	 * @see pythonast.Arg#getArg()
	 * @see #getArg()
	 * @generated
	 */
	EAttribute getArg_Arg();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Arg#getAnnotation <em>Annotation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Annotation</em>'.
	 * @see pythonast.Arg#getAnnotation()
	 * @see #getArg()
	 * @generated
	 */
	EReference getArg_Annotation();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Arg#getType_comment <em>Type comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type comment</em>'.
	 * @see pythonast.Arg#getType_comment()
	 * @see #getArg()
	 * @generated
	 */
	EAttribute getArg_Type_comment();

	/**
	 * Returns the meta object for class '{@link pythonast.Keyword <em>Keyword</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Keyword</em>'.
	 * @see pythonast.Keyword
	 * @generated
	 */
	EClass getKeyword();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Keyword#getArg <em>Arg</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Arg</em>'.
	 * @see pythonast.Keyword#getArg()
	 * @see #getKeyword()
	 * @generated
	 */
	EAttribute getKeyword_Arg();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.Keyword#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.Keyword#getValue()
	 * @see #getKeyword()
	 * @generated
	 */
	EReference getKeyword_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.Alias <em>Alias</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Alias</em>'.
	 * @see pythonast.Alias
	 * @generated
	 */
	EClass getAlias();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Alias#getNameText <em>Name Text</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name Text</em>'.
	 * @see pythonast.Alias#getNameText()
	 * @see #getAlias()
	 * @generated
	 */
	EAttribute getAlias_NameText();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.Alias#getAsname <em>Asname</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Asname</em>'.
	 * @see pythonast.Alias#getAsname()
	 * @see #getAlias()
	 * @generated
	 */
	EAttribute getAlias_Asname();

	/**
	 * Returns the meta object for class '{@link pythonast.WithItem <em>With Item</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>With Item</em>'.
	 * @see pythonast.WithItem
	 * @generated
	 */
	EClass getWithItem();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.WithItem#getContext_expr <em>Context expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Context expr</em>'.
	 * @see pythonast.WithItem#getContext_expr()
	 * @see #getWithItem()
	 * @generated
	 */
	EReference getWithItem_Context_expr();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.WithItem#getOptional_vars <em>Optional vars</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Optional vars</em>'.
	 * @see pythonast.WithItem#getOptional_vars()
	 * @see #getWithItem()
	 * @generated
	 */
	EReference getWithItem_Optional_vars();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchCase <em>Match Case</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Case</em>'.
	 * @see pythonast.MatchCase
	 * @generated
	 */
	EClass getMatchCase();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.MatchCase#getPattern <em>Pattern</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Pattern</em>'.
	 * @see pythonast.MatchCase#getPattern()
	 * @see #getMatchCase()
	 * @generated
	 */
	EReference getMatchCase_Pattern();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.MatchCase#getGuard <em>Guard</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Guard</em>'.
	 * @see pythonast.MatchCase#getGuard()
	 * @see #getMatchCase()
	 * @generated
	 */
	EReference getMatchCase_Guard();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.MatchCase#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see pythonast.MatchCase#getBody()
	 * @see #getMatchCase()
	 * @generated
	 */
	EReference getMatchCase_Body();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchValue <em>Match Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Value</em>'.
	 * @see pythonast.MatchValue
	 * @generated
	 */
	EClass getMatchValue();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.MatchValue#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Value</em>'.
	 * @see pythonast.MatchValue#getValue()
	 * @see #getMatchValue()
	 * @generated
	 */
	EReference getMatchValue_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchSingleton <em>Match Singleton</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Singleton</em>'.
	 * @see pythonast.MatchSingleton
	 * @generated
	 */
	EClass getMatchSingleton();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.MatchSingleton#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see pythonast.MatchSingleton#getValue()
	 * @see #getMatchSingleton()
	 * @generated
	 */
	EAttribute getMatchSingleton_Value();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchSequence <em>Match Sequence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Sequence</em>'.
	 * @see pythonast.MatchSequence
	 * @generated
	 */
	EClass getMatchSequence();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.MatchSequence#getPatterns <em>Patterns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Patterns</em>'.
	 * @see pythonast.MatchSequence#getPatterns()
	 * @see #getMatchSequence()
	 * @generated
	 */
	EReference getMatchSequence_Patterns();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchMapping <em>Match Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Mapping</em>'.
	 * @see pythonast.MatchMapping
	 * @generated
	 */
	EClass getMatchMapping();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.MatchMapping#getKeys <em>Keys</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Keys</em>'.
	 * @see pythonast.MatchMapping#getKeys()
	 * @see #getMatchMapping()
	 * @generated
	 */
	EReference getMatchMapping_Keys();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.MatchMapping#getPatterns <em>Patterns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Patterns</em>'.
	 * @see pythonast.MatchMapping#getPatterns()
	 * @see #getMatchMapping()
	 * @generated
	 */
	EReference getMatchMapping_Patterns();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.MatchMapping#getRest <em>Rest</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rest</em>'.
	 * @see pythonast.MatchMapping#getRest()
	 * @see #getMatchMapping()
	 * @generated
	 */
	EAttribute getMatchMapping_Rest();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchClass <em>Match Class</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Class</em>'.
	 * @see pythonast.MatchClass
	 * @generated
	 */
	EClass getMatchClass();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.MatchClass#getCls <em>Cls</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Cls</em>'.
	 * @see pythonast.MatchClass#getCls()
	 * @see #getMatchClass()
	 * @generated
	 */
	EReference getMatchClass_Cls();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.MatchClass#getPatterns <em>Patterns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Patterns</em>'.
	 * @see pythonast.MatchClass#getPatterns()
	 * @see #getMatchClass()
	 * @generated
	 */
	EReference getMatchClass_Patterns();

	/**
	 * Returns the meta object for the attribute list '{@link pythonast.MatchClass#getKwd_attrs <em>Kwd attrs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Kwd attrs</em>'.
	 * @see pythonast.MatchClass#getKwd_attrs()
	 * @see #getMatchClass()
	 * @generated
	 */
	EAttribute getMatchClass_Kwd_attrs();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.MatchClass#getKwd_patterns <em>Kwd patterns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Kwd patterns</em>'.
	 * @see pythonast.MatchClass#getKwd_patterns()
	 * @see #getMatchClass()
	 * @generated
	 */
	EReference getMatchClass_Kwd_patterns();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchStar <em>Match Star</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Star</em>'.
	 * @see pythonast.MatchStar
	 * @generated
	 */
	EClass getMatchStar();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchAs <em>Match As</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match As</em>'.
	 * @see pythonast.MatchAs
	 * @generated
	 */
	EClass getMatchAs();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.MatchAs#getPattern <em>Pattern</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Pattern</em>'.
	 * @see pythonast.MatchAs#getPattern()
	 * @see #getMatchAs()
	 * @generated
	 */
	EReference getMatchAs_Pattern();

	/**
	 * Returns the meta object for class '{@link pythonast.MatchOr <em>Match Or</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match Or</em>'.
	 * @see pythonast.MatchOr
	 * @generated
	 */
	EClass getMatchOr();

	/**
	 * Returns the meta object for the containment reference list '{@link pythonast.MatchOr#getPatterns <em>Patterns</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Patterns</em>'.
	 * @see pythonast.MatchOr#getPatterns()
	 * @see #getMatchOr()
	 * @generated
	 */
	EReference getMatchOr_Patterns();

	/**
	 * Returns the meta object for class '{@link pythonast.TypeVar <em>Type Var</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Type Var</em>'.
	 * @see pythonast.TypeVar
	 * @generated
	 */
	EClass getTypeVar();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.TypeVar#getBound <em>Bound</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Bound</em>'.
	 * @see pythonast.TypeVar#getBound()
	 * @see #getTypeVar()
	 * @generated
	 */
	EReference getTypeVar_Bound();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.TypeVar#getDefault_value <em>Default value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Default value</em>'.
	 * @see pythonast.TypeVar#getDefault_value()
	 * @see #getTypeVar()
	 * @generated
	 */
	EReference getTypeVar_Default_value();

	/**
	 * Returns the meta object for class '{@link pythonast.ParamSpec <em>Param Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Param Spec</em>'.
	 * @see pythonast.ParamSpec
	 * @generated
	 */
	EClass getParamSpec();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.ParamSpec#getDefault_value <em>Default value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Default value</em>'.
	 * @see pythonast.ParamSpec#getDefault_value()
	 * @see #getParamSpec()
	 * @generated
	 */
	EReference getParamSpec_Default_value();

	/**
	 * Returns the meta object for class '{@link pythonast.TypeVarTuple <em>Type Var Tuple</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Type Var Tuple</em>'.
	 * @see pythonast.TypeVarTuple
	 * @generated
	 */
	EClass getTypeVarTuple();

	/**
	 * Returns the meta object for the containment reference '{@link pythonast.TypeVarTuple#getDefault_value <em>Default value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Default value</em>'.
	 * @see pythonast.TypeVarTuple#getDefault_value()
	 * @see #getTypeVarTuple()
	 * @generated
	 */
	EReference getTypeVarTuple_Default_value();

	/**
	 * Returns the meta object for class '{@link pythonast.TypeIgnore <em>Type Ignore</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Type Ignore</em>'.
	 * @see pythonast.TypeIgnore
	 * @generated
	 */
	EClass getTypeIgnore();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.TypeIgnore#getLinenoty <em>Linenoty</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Linenoty</em>'.
	 * @see pythonast.TypeIgnore#getLinenoty()
	 * @see #getTypeIgnore()
	 * @generated
	 */
	EAttribute getTypeIgnore_Linenoty();

	/**
	 * Returns the meta object for the attribute '{@link pythonast.TypeIgnore#getTag <em>Tag</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Tag</em>'.
	 * @see pythonast.TypeIgnore#getTag()
	 * @see #getTypeIgnore()
	 * @generated
	 */
	EAttribute getTypeIgnore_Tag();

	/**
	 * Returns the meta object for data type '{@link java.lang.String <em>Constant Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Constant Value</em>'.
	 * @see java.lang.String
	 * @model instanceClass="java.lang.String"
	 * @generated
	 */
	EDataType getConstantValue();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	PythonastFactory getPythonastFactory();

} //PythonastPackage

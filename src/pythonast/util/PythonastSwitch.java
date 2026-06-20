/**
 */
package pythonast.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import pythonast.AST;
import pythonast.Add;
import pythonast.Alias;
import pythonast.And;
import pythonast.AnnAssign;
import pythonast.Arg;
import pythonast.Arguments;
import pythonast.Assert;
import pythonast.Assign;
import pythonast.AsyncFor;
import pythonast.AsyncFunctionDef;
import pythonast.AsyncWith;
import pythonast.Attribute;
import pythonast.AugAssign;
import pythonast.Await;
import pythonast.BinOp;
import pythonast.BitAnd;
import pythonast.BitOr;
import pythonast.BitXor;
import pythonast.BoolOp;
import pythonast.BoolOpKind;
import pythonast.Break;
import pythonast.Call;
import pythonast.ClassDef;
import pythonast.CmpOpKind;
import pythonast.Compare;
import pythonast.Comprehension;
import pythonast.Constant;
import pythonast.Continue;
import pythonast.Del;
import pythonast.Delete;
import pythonast.Dict;
import pythonast.DictComp;
import pythonast.Div;
import pythonast.Eq;
import pythonast.Excepthandler;
import pythonast.ExcepthandlerBase;
import pythonast.Expr;
import pythonast.ExprContext;
import pythonast.Expression;
import pythonast.ExpressionBase;
import pythonast.FloorDiv;
import pythonast.For;
import pythonast.FormattedValue;
import pythonast.FunctionDef;
import pythonast.FunctionType;
import pythonast.GeneratorExp;
import pythonast.Global;
import pythonast.Gt;
import pythonast.GtE;
import pythonast.If;
import pythonast.IfExp;
import pythonast.Import;
import pythonast.ImportFrom;
import pythonast.In;
import pythonast.Interactive;
import pythonast.Interpolation;
import pythonast.Invert;
import pythonast.Is;
import pythonast.IsNot;
import pythonast.JoinedStr;
import pythonast.Keyword;
import pythonast.LShift;
import pythonast.Lambda;
import pythonast.List;
import pythonast.ListComp;
import pythonast.Load;
import pythonast.Lt;
import pythonast.LtE;
import pythonast.MatMult;
import pythonast.Match;
import pythonast.MatchAs;
import pythonast.MatchCase;
import pythonast.MatchClass;
import pythonast.MatchMapping;
import pythonast.MatchOr;
import pythonast.MatchSequence;
import pythonast.MatchSingleton;
import pythonast.MatchStar;
import pythonast.MatchValue;
import pythonast.Mod;
import pythonast.ModOp;
import pythonast.Mult;
import pythonast.Name;
import pythonast.NamedElement;
import pythonast.NamedExpr;
import pythonast.Nonlocal;
import pythonast.Not;
import pythonast.NotEq;
import pythonast.NotIn;
import pythonast.OperatorKind;
import pythonast.Or;
import pythonast.ParamSpec;
import pythonast.Pass;
import pythonast.PatternBase;
import pythonast.Pow;
import pythonast.PythonastPackage;
import pythonast.RShift;
import pythonast.Raise;
import pythonast.Return;
import pythonast.Set;
import pythonast.SetComp;
import pythonast.Slice;
import pythonast.Starred;
import pythonast.Stmt;
import pythonast.Store;
import pythonast.Sub;
import pythonast.Subscript;
import pythonast.TemplateStr;
import pythonast.Try;
import pythonast.TryStar;
import pythonast.Tuple;
import pythonast.TypeAlias;
import pythonast.TypeIgnore;
import pythonast.TypeParamBase;
import pythonast.TypeVar;
import pythonast.TypeVarTuple;
import pythonast.UAdd;
import pythonast.USub;
import pythonast.UnaryOp;
import pythonast.UnaryOpKind;
import pythonast.While;
import pythonast.With;
import pythonast.WithItem;
import pythonast.Yield;
import pythonast.YieldFrom;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see pythonast.PythonastPackage
 * @generated
 */
public class PythonastSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static PythonastPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PythonastSwitch() {
		if (modelPackage == null) {
			modelPackage = PythonastPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case PythonastPackage.AST: {
				AST ast = (AST)theEObject;
				T result = caseAST(ast);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.NAMED_ELEMENT: {
				NamedElement namedElement = (NamedElement)theEObject;
				T result = caseNamedElement(namedElement);
				if (result == null) result = caseAST(namedElement);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MOD: {
				Mod mod = (Mod)theEObject;
				T result = caseMod(mod);
				if (result == null) result = caseAST(mod);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.STMT: {
				Stmt stmt = (Stmt)theEObject;
				T result = caseStmt(stmt);
				if (result == null) result = caseAST(stmt);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.EXPRESSION_BASE: {
				ExpressionBase expressionBase = (ExpressionBase)theEObject;
				T result = caseExpressionBase(expressionBase);
				if (result == null) result = caseAST(expressionBase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.EXPR_CONTEXT: {
				ExprContext exprContext = (ExprContext)theEObject;
				T result = caseExprContext(exprContext);
				if (result == null) result = caseAST(exprContext);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.BOOL_OP_KIND: {
				BoolOpKind boolOpKind = (BoolOpKind)theEObject;
				T result = caseBoolOpKind(boolOpKind);
				if (result == null) result = caseAST(boolOpKind);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.OPERATOR_KIND: {
				OperatorKind operatorKind = (OperatorKind)theEObject;
				T result = caseOperatorKind(operatorKind);
				if (result == null) result = caseAST(operatorKind);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.UNARY_OP_KIND: {
				UnaryOpKind unaryOpKind = (UnaryOpKind)theEObject;
				T result = caseUnaryOpKind(unaryOpKind);
				if (result == null) result = caseAST(unaryOpKind);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.CMP_OP_KIND: {
				CmpOpKind cmpOpKind = (CmpOpKind)theEObject;
				T result = caseCmpOpKind(cmpOpKind);
				if (result == null) result = caseAST(cmpOpKind);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.EXCEPTHANDLER_BASE: {
				ExcepthandlerBase excepthandlerBase = (ExcepthandlerBase)theEObject;
				T result = caseExcepthandlerBase(excepthandlerBase);
				if (result == null) result = caseAST(excepthandlerBase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.PATTERN_BASE: {
				PatternBase patternBase = (PatternBase)theEObject;
				T result = casePatternBase(patternBase);
				if (result == null) result = caseAST(patternBase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TYPE_PARAM_BASE: {
				TypeParamBase typeParamBase = (TypeParamBase)theEObject;
				T result = caseTypeParamBase(typeParamBase);
				if (result == null) result = caseAST(typeParamBase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MODULE: {
				pythonast.Module module = (pythonast.Module)theEObject;
				T result = caseModule(module);
				if (result == null) result = caseMod(module);
				if (result == null) result = caseNamedElement(module);
				if (result == null) result = caseAST(module);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.INTERACTIVE: {
				Interactive interactive = (Interactive)theEObject;
				T result = caseInteractive(interactive);
				if (result == null) result = caseMod(interactive);
				if (result == null) result = caseNamedElement(interactive);
				if (result == null) result = caseAST(interactive);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.EXPRESSION: {
				Expression expression = (Expression)theEObject;
				T result = caseExpression(expression);
				if (result == null) result = caseMod(expression);
				if (result == null) result = caseNamedElement(expression);
				if (result == null) result = caseAST(expression);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.FUNCTION_TYPE: {
				FunctionType functionType = (FunctionType)theEObject;
				T result = caseFunctionType(functionType);
				if (result == null) result = caseMod(functionType);
				if (result == null) result = caseNamedElement(functionType);
				if (result == null) result = caseAST(functionType);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.FUNCTION_DEF: {
				FunctionDef functionDef = (FunctionDef)theEObject;
				T result = caseFunctionDef(functionDef);
				if (result == null) result = caseStmt(functionDef);
				if (result == null) result = caseNamedElement(functionDef);
				if (result == null) result = caseAST(functionDef);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ASYNC_FUNCTION_DEF: {
				AsyncFunctionDef asyncFunctionDef = (AsyncFunctionDef)theEObject;
				T result = caseAsyncFunctionDef(asyncFunctionDef);
				if (result == null) result = caseStmt(asyncFunctionDef);
				if (result == null) result = caseNamedElement(asyncFunctionDef);
				if (result == null) result = caseAST(asyncFunctionDef);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.CLASS_DEF: {
				ClassDef classDef = (ClassDef)theEObject;
				T result = caseClassDef(classDef);
				if (result == null) result = caseStmt(classDef);
				if (result == null) result = caseNamedElement(classDef);
				if (result == null) result = caseAST(classDef);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.RETURN: {
				Return return_ = (Return)theEObject;
				T result = caseReturn(return_);
				if (result == null) result = caseStmt(return_);
				if (result == null) result = caseNamedElement(return_);
				if (result == null) result = caseAST(return_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.DELETE: {
				Delete delete = (Delete)theEObject;
				T result = caseDelete(delete);
				if (result == null) result = caseStmt(delete);
				if (result == null) result = caseNamedElement(delete);
				if (result == null) result = caseAST(delete);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ASSIGN: {
				Assign assign = (Assign)theEObject;
				T result = caseAssign(assign);
				if (result == null) result = caseStmt(assign);
				if (result == null) result = caseNamedElement(assign);
				if (result == null) result = caseAST(assign);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TYPE_ALIAS: {
				TypeAlias typeAlias = (TypeAlias)theEObject;
				T result = caseTypeAlias(typeAlias);
				if (result == null) result = caseStmt(typeAlias);
				if (result == null) result = caseNamedElement(typeAlias);
				if (result == null) result = caseAST(typeAlias);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.AUG_ASSIGN: {
				AugAssign augAssign = (AugAssign)theEObject;
				T result = caseAugAssign(augAssign);
				if (result == null) result = caseStmt(augAssign);
				if (result == null) result = caseNamedElement(augAssign);
				if (result == null) result = caseAST(augAssign);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ANN_ASSIGN: {
				AnnAssign annAssign = (AnnAssign)theEObject;
				T result = caseAnnAssign(annAssign);
				if (result == null) result = caseStmt(annAssign);
				if (result == null) result = caseNamedElement(annAssign);
				if (result == null) result = caseAST(annAssign);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.FOR: {
				For for_ = (For)theEObject;
				T result = caseFor(for_);
				if (result == null) result = caseStmt(for_);
				if (result == null) result = caseNamedElement(for_);
				if (result == null) result = caseAST(for_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ASYNC_FOR: {
				AsyncFor asyncFor = (AsyncFor)theEObject;
				T result = caseAsyncFor(asyncFor);
				if (result == null) result = caseStmt(asyncFor);
				if (result == null) result = caseNamedElement(asyncFor);
				if (result == null) result = caseAST(asyncFor);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.WHILE: {
				While while_ = (While)theEObject;
				T result = caseWhile(while_);
				if (result == null) result = caseStmt(while_);
				if (result == null) result = caseNamedElement(while_);
				if (result == null) result = caseAST(while_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.IF: {
				If if_ = (If)theEObject;
				T result = caseIf(if_);
				if (result == null) result = caseStmt(if_);
				if (result == null) result = caseNamedElement(if_);
				if (result == null) result = caseAST(if_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.WITH: {
				With with = (With)theEObject;
				T result = caseWith(with);
				if (result == null) result = caseStmt(with);
				if (result == null) result = caseNamedElement(with);
				if (result == null) result = caseAST(with);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ASYNC_WITH: {
				AsyncWith asyncWith = (AsyncWith)theEObject;
				T result = caseAsyncWith(asyncWith);
				if (result == null) result = caseStmt(asyncWith);
				if (result == null) result = caseNamedElement(asyncWith);
				if (result == null) result = caseAST(asyncWith);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH: {
				Match match = (Match)theEObject;
				T result = caseMatch(match);
				if (result == null) result = caseStmt(match);
				if (result == null) result = caseNamedElement(match);
				if (result == null) result = caseAST(match);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.RAISE: {
				Raise raise = (Raise)theEObject;
				T result = caseRaise(raise);
				if (result == null) result = caseStmt(raise);
				if (result == null) result = caseNamedElement(raise);
				if (result == null) result = caseAST(raise);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TRY: {
				Try try_ = (Try)theEObject;
				T result = caseTry(try_);
				if (result == null) result = caseStmt(try_);
				if (result == null) result = caseNamedElement(try_);
				if (result == null) result = caseAST(try_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TRY_STAR: {
				TryStar tryStar = (TryStar)theEObject;
				T result = caseTryStar(tryStar);
				if (result == null) result = caseStmt(tryStar);
				if (result == null) result = caseNamedElement(tryStar);
				if (result == null) result = caseAST(tryStar);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ASSERT: {
				Assert assert_ = (Assert)theEObject;
				T result = caseAssert(assert_);
				if (result == null) result = caseStmt(assert_);
				if (result == null) result = caseNamedElement(assert_);
				if (result == null) result = caseAST(assert_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.IMPORT: {
				Import import_ = (Import)theEObject;
				T result = caseImport(import_);
				if (result == null) result = caseStmt(import_);
				if (result == null) result = caseNamedElement(import_);
				if (result == null) result = caseAST(import_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.IMPORT_FROM: {
				ImportFrom importFrom = (ImportFrom)theEObject;
				T result = caseImportFrom(importFrom);
				if (result == null) result = caseStmt(importFrom);
				if (result == null) result = caseNamedElement(importFrom);
				if (result == null) result = caseAST(importFrom);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.GLOBAL: {
				Global global = (Global)theEObject;
				T result = caseGlobal(global);
				if (result == null) result = caseStmt(global);
				if (result == null) result = caseNamedElement(global);
				if (result == null) result = caseAST(global);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.NONLOCAL: {
				Nonlocal nonlocal = (Nonlocal)theEObject;
				T result = caseNonlocal(nonlocal);
				if (result == null) result = caseStmt(nonlocal);
				if (result == null) result = caseNamedElement(nonlocal);
				if (result == null) result = caseAST(nonlocal);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.EXPR: {
				Expr expr = (Expr)theEObject;
				T result = caseExpr(expr);
				if (result == null) result = caseStmt(expr);
				if (result == null) result = caseNamedElement(expr);
				if (result == null) result = caseAST(expr);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.PASS: {
				Pass pass = (Pass)theEObject;
				T result = casePass(pass);
				if (result == null) result = caseStmt(pass);
				if (result == null) result = caseNamedElement(pass);
				if (result == null) result = caseAST(pass);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.BREAK: {
				Break break_ = (Break)theEObject;
				T result = caseBreak(break_);
				if (result == null) result = caseStmt(break_);
				if (result == null) result = caseNamedElement(break_);
				if (result == null) result = caseAST(break_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.CONTINUE: {
				Continue continue_ = (Continue)theEObject;
				T result = caseContinue(continue_);
				if (result == null) result = caseStmt(continue_);
				if (result == null) result = caseNamedElement(continue_);
				if (result == null) result = caseAST(continue_);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.BOOL_OP: {
				BoolOp boolOp = (BoolOp)theEObject;
				T result = caseBoolOp(boolOp);
				if (result == null) result = caseExpressionBase(boolOp);
				if (result == null) result = caseNamedElement(boolOp);
				if (result == null) result = caseAST(boolOp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.NAMED_EXPR: {
				NamedExpr namedExpr = (NamedExpr)theEObject;
				T result = caseNamedExpr(namedExpr);
				if (result == null) result = caseExpressionBase(namedExpr);
				if (result == null) result = caseNamedElement(namedExpr);
				if (result == null) result = caseAST(namedExpr);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.BIN_OP: {
				BinOp binOp = (BinOp)theEObject;
				T result = caseBinOp(binOp);
				if (result == null) result = caseExpressionBase(binOp);
				if (result == null) result = caseNamedElement(binOp);
				if (result == null) result = caseAST(binOp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.UNARY_OP: {
				UnaryOp unaryOp = (UnaryOp)theEObject;
				T result = caseUnaryOp(unaryOp);
				if (result == null) result = caseExpressionBase(unaryOp);
				if (result == null) result = caseNamedElement(unaryOp);
				if (result == null) result = caseAST(unaryOp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.LAMBDA: {
				Lambda lambda = (Lambda)theEObject;
				T result = caseLambda(lambda);
				if (result == null) result = caseExpressionBase(lambda);
				if (result == null) result = caseNamedElement(lambda);
				if (result == null) result = caseAST(lambda);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.IF_EXP: {
				IfExp ifExp = (IfExp)theEObject;
				T result = caseIfExp(ifExp);
				if (result == null) result = caseExpressionBase(ifExp);
				if (result == null) result = caseNamedElement(ifExp);
				if (result == null) result = caseAST(ifExp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.DICT: {
				Dict dict = (Dict)theEObject;
				T result = caseDict(dict);
				if (result == null) result = caseExpressionBase(dict);
				if (result == null) result = caseNamedElement(dict);
				if (result == null) result = caseAST(dict);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.SET: {
				Set set = (Set)theEObject;
				T result = caseSet(set);
				if (result == null) result = caseExpressionBase(set);
				if (result == null) result = caseNamedElement(set);
				if (result == null) result = caseAST(set);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.LIST_COMP: {
				ListComp listComp = (ListComp)theEObject;
				T result = caseListComp(listComp);
				if (result == null) result = caseExpressionBase(listComp);
				if (result == null) result = caseNamedElement(listComp);
				if (result == null) result = caseAST(listComp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.SET_COMP: {
				SetComp setComp = (SetComp)theEObject;
				T result = caseSetComp(setComp);
				if (result == null) result = caseExpressionBase(setComp);
				if (result == null) result = caseNamedElement(setComp);
				if (result == null) result = caseAST(setComp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.DICT_COMP: {
				DictComp dictComp = (DictComp)theEObject;
				T result = caseDictComp(dictComp);
				if (result == null) result = caseExpressionBase(dictComp);
				if (result == null) result = caseNamedElement(dictComp);
				if (result == null) result = caseAST(dictComp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.GENERATOR_EXP: {
				GeneratorExp generatorExp = (GeneratorExp)theEObject;
				T result = caseGeneratorExp(generatorExp);
				if (result == null) result = caseExpressionBase(generatorExp);
				if (result == null) result = caseNamedElement(generatorExp);
				if (result == null) result = caseAST(generatorExp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.AWAIT: {
				Await await = (Await)theEObject;
				T result = caseAwait(await);
				if (result == null) result = caseExpressionBase(await);
				if (result == null) result = caseNamedElement(await);
				if (result == null) result = caseAST(await);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.YIELD: {
				Yield yield = (Yield)theEObject;
				T result = caseYield(yield);
				if (result == null) result = caseExpressionBase(yield);
				if (result == null) result = caseNamedElement(yield);
				if (result == null) result = caseAST(yield);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.YIELD_FROM: {
				YieldFrom yieldFrom = (YieldFrom)theEObject;
				T result = caseYieldFrom(yieldFrom);
				if (result == null) result = caseExpressionBase(yieldFrom);
				if (result == null) result = caseNamedElement(yieldFrom);
				if (result == null) result = caseAST(yieldFrom);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.COMPARE: {
				Compare compare = (Compare)theEObject;
				T result = caseCompare(compare);
				if (result == null) result = caseExpressionBase(compare);
				if (result == null) result = caseNamedElement(compare);
				if (result == null) result = caseAST(compare);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.CALL: {
				Call call = (Call)theEObject;
				T result = caseCall(call);
				if (result == null) result = caseExpressionBase(call);
				if (result == null) result = caseNamedElement(call);
				if (result == null) result = caseAST(call);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.FORMATTED_VALUE: {
				FormattedValue formattedValue = (FormattedValue)theEObject;
				T result = caseFormattedValue(formattedValue);
				if (result == null) result = caseExpressionBase(formattedValue);
				if (result == null) result = caseNamedElement(formattedValue);
				if (result == null) result = caseAST(formattedValue);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.INTERPOLATION: {
				Interpolation interpolation = (Interpolation)theEObject;
				T result = caseInterpolation(interpolation);
				if (result == null) result = caseExpressionBase(interpolation);
				if (result == null) result = caseNamedElement(interpolation);
				if (result == null) result = caseAST(interpolation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.JOINED_STR: {
				JoinedStr joinedStr = (JoinedStr)theEObject;
				T result = caseJoinedStr(joinedStr);
				if (result == null) result = caseExpressionBase(joinedStr);
				if (result == null) result = caseNamedElement(joinedStr);
				if (result == null) result = caseAST(joinedStr);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TEMPLATE_STR: {
				TemplateStr templateStr = (TemplateStr)theEObject;
				T result = caseTemplateStr(templateStr);
				if (result == null) result = caseExpressionBase(templateStr);
				if (result == null) result = caseNamedElement(templateStr);
				if (result == null) result = caseAST(templateStr);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.CONSTANT: {
				Constant constant = (Constant)theEObject;
				T result = caseConstant(constant);
				if (result == null) result = caseExpressionBase(constant);
				if (result == null) result = caseNamedElement(constant);
				if (result == null) result = caseAST(constant);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ATTRIBUTE: {
				Attribute attribute = (Attribute)theEObject;
				T result = caseAttribute(attribute);
				if (result == null) result = caseExpressionBase(attribute);
				if (result == null) result = caseNamedElement(attribute);
				if (result == null) result = caseAST(attribute);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.SUBSCRIPT: {
				Subscript subscript = (Subscript)theEObject;
				T result = caseSubscript(subscript);
				if (result == null) result = caseExpressionBase(subscript);
				if (result == null) result = caseNamedElement(subscript);
				if (result == null) result = caseAST(subscript);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.STARRED: {
				Starred starred = (Starred)theEObject;
				T result = caseStarred(starred);
				if (result == null) result = caseExpressionBase(starred);
				if (result == null) result = caseNamedElement(starred);
				if (result == null) result = caseAST(starred);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.NAME: {
				Name name = (Name)theEObject;
				T result = caseName(name);
				if (result == null) result = caseExpressionBase(name);
				if (result == null) result = caseNamedElement(name);
				if (result == null) result = caseAST(name);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.LIST: {
				List list = (List)theEObject;
				T result = caseList(list);
				if (result == null) result = caseExpressionBase(list);
				if (result == null) result = caseNamedElement(list);
				if (result == null) result = caseAST(list);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TUPLE: {
				Tuple tuple = (Tuple)theEObject;
				T result = caseTuple(tuple);
				if (result == null) result = caseExpressionBase(tuple);
				if (result == null) result = caseNamedElement(tuple);
				if (result == null) result = caseAST(tuple);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.SLICE: {
				Slice slice = (Slice)theEObject;
				T result = caseSlice(slice);
				if (result == null) result = caseExpressionBase(slice);
				if (result == null) result = caseNamedElement(slice);
				if (result == null) result = caseAST(slice);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.LOAD: {
				Load load = (Load)theEObject;
				T result = caseLoad(load);
				if (result == null) result = caseExprContext(load);
				if (result == null) result = caseNamedElement(load);
				if (result == null) result = caseAST(load);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.STORE: {
				Store store = (Store)theEObject;
				T result = caseStore(store);
				if (result == null) result = caseExprContext(store);
				if (result == null) result = caseNamedElement(store);
				if (result == null) result = caseAST(store);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.DEL: {
				Del del = (Del)theEObject;
				T result = caseDel(del);
				if (result == null) result = caseExprContext(del);
				if (result == null) result = caseNamedElement(del);
				if (result == null) result = caseAST(del);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.AND: {
				And and = (And)theEObject;
				T result = caseAnd(and);
				if (result == null) result = caseBoolOpKind(and);
				if (result == null) result = caseNamedElement(and);
				if (result == null) result = caseAST(and);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.OR: {
				Or or = (Or)theEObject;
				T result = caseOr(or);
				if (result == null) result = caseBoolOpKind(or);
				if (result == null) result = caseNamedElement(or);
				if (result == null) result = caseAST(or);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ADD: {
				Add add = (Add)theEObject;
				T result = caseAdd(add);
				if (result == null) result = caseOperatorKind(add);
				if (result == null) result = caseNamedElement(add);
				if (result == null) result = caseAST(add);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.SUB: {
				Sub sub = (Sub)theEObject;
				T result = caseSub(sub);
				if (result == null) result = caseOperatorKind(sub);
				if (result == null) result = caseNamedElement(sub);
				if (result == null) result = caseAST(sub);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MULT: {
				Mult mult = (Mult)theEObject;
				T result = caseMult(mult);
				if (result == null) result = caseOperatorKind(mult);
				if (result == null) result = caseNamedElement(mult);
				if (result == null) result = caseAST(mult);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MAT_MULT: {
				MatMult matMult = (MatMult)theEObject;
				T result = caseMatMult(matMult);
				if (result == null) result = caseOperatorKind(matMult);
				if (result == null) result = caseNamedElement(matMult);
				if (result == null) result = caseAST(matMult);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.DIV: {
				Div div = (Div)theEObject;
				T result = caseDiv(div);
				if (result == null) result = caseOperatorKind(div);
				if (result == null) result = caseNamedElement(div);
				if (result == null) result = caseAST(div);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MOD_OP: {
				ModOp modOp = (ModOp)theEObject;
				T result = caseModOp(modOp);
				if (result == null) result = caseOperatorKind(modOp);
				if (result == null) result = caseNamedElement(modOp);
				if (result == null) result = caseAST(modOp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.POW: {
				Pow pow = (Pow)theEObject;
				T result = casePow(pow);
				if (result == null) result = caseOperatorKind(pow);
				if (result == null) result = caseNamedElement(pow);
				if (result == null) result = caseAST(pow);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.LSHIFT: {
				LShift lShift = (LShift)theEObject;
				T result = caseLShift(lShift);
				if (result == null) result = caseOperatorKind(lShift);
				if (result == null) result = caseNamedElement(lShift);
				if (result == null) result = caseAST(lShift);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.RSHIFT: {
				RShift rShift = (RShift)theEObject;
				T result = caseRShift(rShift);
				if (result == null) result = caseOperatorKind(rShift);
				if (result == null) result = caseNamedElement(rShift);
				if (result == null) result = caseAST(rShift);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.BIT_OR: {
				BitOr bitOr = (BitOr)theEObject;
				T result = caseBitOr(bitOr);
				if (result == null) result = caseOperatorKind(bitOr);
				if (result == null) result = caseNamedElement(bitOr);
				if (result == null) result = caseAST(bitOr);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.BIT_XOR: {
				BitXor bitXor = (BitXor)theEObject;
				T result = caseBitXor(bitXor);
				if (result == null) result = caseOperatorKind(bitXor);
				if (result == null) result = caseNamedElement(bitXor);
				if (result == null) result = caseAST(bitXor);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.BIT_AND: {
				BitAnd bitAnd = (BitAnd)theEObject;
				T result = caseBitAnd(bitAnd);
				if (result == null) result = caseOperatorKind(bitAnd);
				if (result == null) result = caseNamedElement(bitAnd);
				if (result == null) result = caseAST(bitAnd);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.FLOOR_DIV: {
				FloorDiv floorDiv = (FloorDiv)theEObject;
				T result = caseFloorDiv(floorDiv);
				if (result == null) result = caseOperatorKind(floorDiv);
				if (result == null) result = caseNamedElement(floorDiv);
				if (result == null) result = caseAST(floorDiv);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.INVERT: {
				Invert invert = (Invert)theEObject;
				T result = caseInvert(invert);
				if (result == null) result = caseUnaryOpKind(invert);
				if (result == null) result = caseNamedElement(invert);
				if (result == null) result = caseAST(invert);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.NOT: {
				Not not = (Not)theEObject;
				T result = caseNot(not);
				if (result == null) result = caseUnaryOpKind(not);
				if (result == null) result = caseNamedElement(not);
				if (result == null) result = caseAST(not);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.UADD: {
				UAdd uAdd = (UAdd)theEObject;
				T result = caseUAdd(uAdd);
				if (result == null) result = caseUnaryOpKind(uAdd);
				if (result == null) result = caseNamedElement(uAdd);
				if (result == null) result = caseAST(uAdd);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.USUB: {
				USub uSub = (USub)theEObject;
				T result = caseUSub(uSub);
				if (result == null) result = caseUnaryOpKind(uSub);
				if (result == null) result = caseNamedElement(uSub);
				if (result == null) result = caseAST(uSub);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.EQ: {
				Eq eq = (Eq)theEObject;
				T result = caseEq(eq);
				if (result == null) result = caseCmpOpKind(eq);
				if (result == null) result = caseNamedElement(eq);
				if (result == null) result = caseAST(eq);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.NOT_EQ: {
				NotEq notEq = (NotEq)theEObject;
				T result = caseNotEq(notEq);
				if (result == null) result = caseCmpOpKind(notEq);
				if (result == null) result = caseNamedElement(notEq);
				if (result == null) result = caseAST(notEq);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.LT: {
				Lt lt = (Lt)theEObject;
				T result = caseLt(lt);
				if (result == null) result = caseCmpOpKind(lt);
				if (result == null) result = caseNamedElement(lt);
				if (result == null) result = caseAST(lt);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.LT_E: {
				LtE ltE = (LtE)theEObject;
				T result = caseLtE(ltE);
				if (result == null) result = caseCmpOpKind(ltE);
				if (result == null) result = caseNamedElement(ltE);
				if (result == null) result = caseAST(ltE);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.GT: {
				Gt gt = (Gt)theEObject;
				T result = caseGt(gt);
				if (result == null) result = caseCmpOpKind(gt);
				if (result == null) result = caseNamedElement(gt);
				if (result == null) result = caseAST(gt);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.GT_E: {
				GtE gtE = (GtE)theEObject;
				T result = caseGtE(gtE);
				if (result == null) result = caseCmpOpKind(gtE);
				if (result == null) result = caseNamedElement(gtE);
				if (result == null) result = caseAST(gtE);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.IS: {
				Is is = (Is)theEObject;
				T result = caseIs(is);
				if (result == null) result = caseCmpOpKind(is);
				if (result == null) result = caseNamedElement(is);
				if (result == null) result = caseAST(is);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.IS_NOT: {
				IsNot isNot = (IsNot)theEObject;
				T result = caseIsNot(isNot);
				if (result == null) result = caseCmpOpKind(isNot);
				if (result == null) result = caseNamedElement(isNot);
				if (result == null) result = caseAST(isNot);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.IN: {
				In in = (In)theEObject;
				T result = caseIn(in);
				if (result == null) result = caseCmpOpKind(in);
				if (result == null) result = caseNamedElement(in);
				if (result == null) result = caseAST(in);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.NOT_IN: {
				NotIn notIn = (NotIn)theEObject;
				T result = caseNotIn(notIn);
				if (result == null) result = caseCmpOpKind(notIn);
				if (result == null) result = caseNamedElement(notIn);
				if (result == null) result = caseAST(notIn);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.COMPREHENSION: {
				Comprehension comprehension = (Comprehension)theEObject;
				T result = caseComprehension(comprehension);
				if (result == null) result = caseNamedElement(comprehension);
				if (result == null) result = caseAST(comprehension);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.EXCEPTHANDLER: {
				Excepthandler excepthandler = (Excepthandler)theEObject;
				T result = caseExcepthandler(excepthandler);
				if (result == null) result = caseExcepthandlerBase(excepthandler);
				if (result == null) result = caseNamedElement(excepthandler);
				if (result == null) result = caseAST(excepthandler);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ARGUMENTS: {
				Arguments arguments = (Arguments)theEObject;
				T result = caseArguments(arguments);
				if (result == null) result = caseNamedElement(arguments);
				if (result == null) result = caseAST(arguments);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ARG: {
				Arg arg = (Arg)theEObject;
				T result = caseArg(arg);
				if (result == null) result = caseNamedElement(arg);
				if (result == null) result = caseAST(arg);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.KEYWORD: {
				Keyword keyword = (Keyword)theEObject;
				T result = caseKeyword(keyword);
				if (result == null) result = caseNamedElement(keyword);
				if (result == null) result = caseAST(keyword);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.ALIAS: {
				Alias alias = (Alias)theEObject;
				T result = caseAlias(alias);
				if (result == null) result = caseNamedElement(alias);
				if (result == null) result = caseAST(alias);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.WITH_ITEM: {
				WithItem withItem = (WithItem)theEObject;
				T result = caseWithItem(withItem);
				if (result == null) result = caseNamedElement(withItem);
				if (result == null) result = caseAST(withItem);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_CASE: {
				MatchCase matchCase = (MatchCase)theEObject;
				T result = caseMatchCase(matchCase);
				if (result == null) result = caseNamedElement(matchCase);
				if (result == null) result = caseAST(matchCase);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_VALUE: {
				MatchValue matchValue = (MatchValue)theEObject;
				T result = caseMatchValue(matchValue);
				if (result == null) result = casePatternBase(matchValue);
				if (result == null) result = caseNamedElement(matchValue);
				if (result == null) result = caseAST(matchValue);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_SINGLETON: {
				MatchSingleton matchSingleton = (MatchSingleton)theEObject;
				T result = caseMatchSingleton(matchSingleton);
				if (result == null) result = casePatternBase(matchSingleton);
				if (result == null) result = caseNamedElement(matchSingleton);
				if (result == null) result = caseAST(matchSingleton);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_SEQUENCE: {
				MatchSequence matchSequence = (MatchSequence)theEObject;
				T result = caseMatchSequence(matchSequence);
				if (result == null) result = casePatternBase(matchSequence);
				if (result == null) result = caseNamedElement(matchSequence);
				if (result == null) result = caseAST(matchSequence);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_MAPPING: {
				MatchMapping matchMapping = (MatchMapping)theEObject;
				T result = caseMatchMapping(matchMapping);
				if (result == null) result = casePatternBase(matchMapping);
				if (result == null) result = caseNamedElement(matchMapping);
				if (result == null) result = caseAST(matchMapping);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_CLASS: {
				MatchClass matchClass = (MatchClass)theEObject;
				T result = caseMatchClass(matchClass);
				if (result == null) result = casePatternBase(matchClass);
				if (result == null) result = caseNamedElement(matchClass);
				if (result == null) result = caseAST(matchClass);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_STAR: {
				MatchStar matchStar = (MatchStar)theEObject;
				T result = caseMatchStar(matchStar);
				if (result == null) result = casePatternBase(matchStar);
				if (result == null) result = caseNamedElement(matchStar);
				if (result == null) result = caseAST(matchStar);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_AS: {
				MatchAs matchAs = (MatchAs)theEObject;
				T result = caseMatchAs(matchAs);
				if (result == null) result = casePatternBase(matchAs);
				if (result == null) result = caseNamedElement(matchAs);
				if (result == null) result = caseAST(matchAs);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.MATCH_OR: {
				MatchOr matchOr = (MatchOr)theEObject;
				T result = caseMatchOr(matchOr);
				if (result == null) result = casePatternBase(matchOr);
				if (result == null) result = caseNamedElement(matchOr);
				if (result == null) result = caseAST(matchOr);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TYPE_VAR: {
				TypeVar typeVar = (TypeVar)theEObject;
				T result = caseTypeVar(typeVar);
				if (result == null) result = caseTypeParamBase(typeVar);
				if (result == null) result = caseNamedElement(typeVar);
				if (result == null) result = caseAST(typeVar);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.PARAM_SPEC: {
				ParamSpec paramSpec = (ParamSpec)theEObject;
				T result = caseParamSpec(paramSpec);
				if (result == null) result = caseTypeParamBase(paramSpec);
				if (result == null) result = caseNamedElement(paramSpec);
				if (result == null) result = caseAST(paramSpec);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TYPE_VAR_TUPLE: {
				TypeVarTuple typeVarTuple = (TypeVarTuple)theEObject;
				T result = caseTypeVarTuple(typeVarTuple);
				if (result == null) result = caseTypeParamBase(typeVarTuple);
				if (result == null) result = caseNamedElement(typeVarTuple);
				if (result == null) result = caseAST(typeVarTuple);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case PythonastPackage.TYPE_IGNORE: {
				TypeIgnore typeIgnore = (TypeIgnore)theEObject;
				T result = caseTypeIgnore(typeIgnore);
				if (result == null) result = caseNamedElement(typeIgnore);
				if (result == null) result = caseAST(typeIgnore);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>AST</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>AST</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAST(AST object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Element</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedElement(NamedElement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Mod</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Mod</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMod(Mod object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Stmt</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Stmt</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStmt(Stmt object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expression Base</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expression Base</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpressionBase(ExpressionBase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expr Context</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expr Context</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExprContext(ExprContext object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bool Op Kind</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bool Op Kind</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBoolOpKind(BoolOpKind object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Operator Kind</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Operator Kind</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseOperatorKind(OperatorKind object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Unary Op Kind</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Unary Op Kind</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUnaryOpKind(UnaryOpKind object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Cmp Op Kind</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Cmp Op Kind</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCmpOpKind(CmpOpKind object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Excepthandler Base</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Excepthandler Base</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExcepthandlerBase(ExcepthandlerBase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Pattern Base</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Pattern Base</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePatternBase(PatternBase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Param Base</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Param Base</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeParamBase(TypeParamBase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Module</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Module</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModule(pythonast.Module object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Interactive</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Interactive</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseInteractive(Interactive object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expression</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expression</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpression(Expression object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Function Type</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Function Type</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFunctionType(FunctionType object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Function Def</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Function Def</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFunctionDef(FunctionDef object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Async Function Def</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Async Function Def</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAsyncFunctionDef(AsyncFunctionDef object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Class Def</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Class Def</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseClassDef(ClassDef object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Return</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Return</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReturn(Return object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Delete</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Delete</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDelete(Delete object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Assign</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Assign</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAssign(Assign object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Alias</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Alias</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeAlias(TypeAlias object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Aug Assign</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Aug Assign</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAugAssign(AugAssign object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Ann Assign</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Ann Assign</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAnnAssign(AnnAssign object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>For</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>For</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFor(For object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Async For</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Async For</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAsyncFor(AsyncFor object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>While</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>While</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWhile(While object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>If</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>If</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIf(If object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>With</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>With</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWith(With object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Async With</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Async With</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAsyncWith(AsyncWith object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatch(Match object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Raise</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Raise</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRaise(Raise object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Try</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Try</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTry(Try object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Try Star</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Try Star</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTryStar(TryStar object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Assert</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Assert</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAssert(Assert object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Import</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Import</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseImport(Import object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Import From</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Import From</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseImportFrom(ImportFrom object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Global</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Global</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGlobal(Global object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Nonlocal</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Nonlocal</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNonlocal(Nonlocal object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpr(Expr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Pass</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Pass</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePass(Pass object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Break</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Break</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBreak(Break object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Continue</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Continue</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseContinue(Continue object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bool Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bool Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBoolOp(BoolOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Named Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Named Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNamedExpr(NamedExpr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bin Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bin Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBinOp(BinOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Unary Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Unary Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUnaryOp(UnaryOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Lambda</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Lambda</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLambda(Lambda object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>If Exp</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>If Exp</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIfExp(IfExp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Dict</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dict</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDict(Dict object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Set</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Set</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSet(Set object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>List Comp</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>List Comp</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseListComp(ListComp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Set Comp</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Set Comp</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSetComp(SetComp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Dict Comp</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Dict Comp</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDictComp(DictComp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Generator Exp</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Generator Exp</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGeneratorExp(GeneratorExp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Await</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Await</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAwait(Await object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Yield</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Yield</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseYield(Yield object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Yield From</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Yield From</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseYieldFrom(YieldFrom object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Compare</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Compare</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCompare(Compare object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Call</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Call</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCall(Call object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Formatted Value</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Formatted Value</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFormattedValue(FormattedValue object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Interpolation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Interpolation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseInterpolation(Interpolation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Joined Str</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Joined Str</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseJoinedStr(JoinedStr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Template Str</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Template Str</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTemplateStr(TemplateStr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Constant</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Constant</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseConstant(Constant object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Attribute</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Attribute</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAttribute(Attribute object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Subscript</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Subscript</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSubscript(Subscript object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Starred</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Starred</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStarred(Starred object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Name</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Name</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseName(Name object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>List</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>List</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseList(List object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Tuple</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Tuple</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTuple(Tuple object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Slice</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Slice</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSlice(Slice object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Load</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Load</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLoad(Load object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Store</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Store</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStore(Store object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Del</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Del</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDel(Del object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>And</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>And</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAnd(And object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Or</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Or</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseOr(Or object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Add</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Add</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAdd(Add object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sub</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sub</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSub(Sub object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Mult</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Mult</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMult(Mult object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Mat Mult</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Mat Mult</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatMult(MatMult object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Div</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Div</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDiv(Div object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Mod Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Mod Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseModOp(ModOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Pow</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Pow</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePow(Pow object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>LShift</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>LShift</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLShift(LShift object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>RShift</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>RShift</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRShift(RShift object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bit Or</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bit Or</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBitOr(BitOr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bit Xor</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bit Xor</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBitXor(BitXor object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Bit And</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Bit And</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBitAnd(BitAnd object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Floor Div</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Floor Div</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFloorDiv(FloorDiv object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Invert</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Invert</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseInvert(Invert object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Not</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Not</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNot(Not object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>UAdd</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>UAdd</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUAdd(UAdd object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>USub</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>USub</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUSub(USub object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Eq</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Eq</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEq(Eq object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Not Eq</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Not Eq</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNotEq(NotEq object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Lt</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Lt</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLt(Lt object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Lt E</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Lt E</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLtE(LtE object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Gt</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Gt</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGt(Gt object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Gt E</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Gt E</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGtE(GtE object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Is</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Is</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIs(Is object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Is Not</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Is Not</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIsNot(IsNot object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>In</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>In</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIn(In object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Not In</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Not In</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNotIn(NotIn object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Comprehension</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Comprehension</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseComprehension(Comprehension object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Excepthandler</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Excepthandler</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExcepthandler(Excepthandler object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Arguments</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Arguments</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseArguments(Arguments object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Arg</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Arg</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseArg(Arg object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Keyword</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Keyword</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseKeyword(Keyword object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Alias</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Alias</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAlias(Alias object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>With Item</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>With Item</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseWithItem(WithItem object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Case</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Case</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchCase(MatchCase object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Value</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Value</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchValue(MatchValue object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Singleton</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Singleton</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchSingleton(MatchSingleton object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Sequence</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Sequence</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchSequence(MatchSequence object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Mapping</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Mapping</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchMapping(MatchMapping object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Class</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Class</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchClass(MatchClass object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Star</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Star</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchStar(MatchStar object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match As</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match As</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchAs(MatchAs object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Match Or</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Match Or</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMatchOr(MatchOr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Var</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Var</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeVar(TypeVar object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Param Spec</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Param Spec</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseParamSpec(ParamSpec object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Var Tuple</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Var Tuple</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeVarTuple(TypeVarTuple object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type Ignore</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type Ignore</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTypeIgnore(TypeIgnore object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //PythonastSwitch

/**
 */
package pythonast.util;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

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
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see pythonast.PythonastPackage
 * @generated
 */
public class PythonastAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static PythonastPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PythonastAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = PythonastPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject)object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PythonastSwitch<Adapter> modelSwitch =
		new PythonastSwitch<Adapter>() {
			@Override
			public Adapter caseAST(AST object) {
				return createASTAdapter();
			}
			@Override
			public Adapter caseNamedElement(NamedElement object) {
				return createNamedElementAdapter();
			}
			@Override
			public Adapter caseMod(Mod object) {
				return createModAdapter();
			}
			@Override
			public Adapter caseStmt(Stmt object) {
				return createStmtAdapter();
			}
			@Override
			public Adapter caseExpressionBase(ExpressionBase object) {
				return createExpressionBaseAdapter();
			}
			@Override
			public Adapter caseExprContext(ExprContext object) {
				return createExprContextAdapter();
			}
			@Override
			public Adapter caseBoolOpKind(BoolOpKind object) {
				return createBoolOpKindAdapter();
			}
			@Override
			public Adapter caseOperatorKind(OperatorKind object) {
				return createOperatorKindAdapter();
			}
			@Override
			public Adapter caseUnaryOpKind(UnaryOpKind object) {
				return createUnaryOpKindAdapter();
			}
			@Override
			public Adapter caseCmpOpKind(CmpOpKind object) {
				return createCmpOpKindAdapter();
			}
			@Override
			public Adapter caseExcepthandlerBase(ExcepthandlerBase object) {
				return createExcepthandlerBaseAdapter();
			}
			@Override
			public Adapter casePatternBase(PatternBase object) {
				return createPatternBaseAdapter();
			}
			@Override
			public Adapter caseTypeParamBase(TypeParamBase object) {
				return createTypeParamBaseAdapter();
			}
			@Override
			public Adapter caseModule(pythonast.Module object) {
				return createModuleAdapter();
			}
			@Override
			public Adapter caseInteractive(Interactive object) {
				return createInteractiveAdapter();
			}
			@Override
			public Adapter caseExpression(Expression object) {
				return createExpressionAdapter();
			}
			@Override
			public Adapter caseFunctionType(FunctionType object) {
				return createFunctionTypeAdapter();
			}
			@Override
			public Adapter caseFunctionDef(FunctionDef object) {
				return createFunctionDefAdapter();
			}
			@Override
			public Adapter caseAsyncFunctionDef(AsyncFunctionDef object) {
				return createAsyncFunctionDefAdapter();
			}
			@Override
			public Adapter caseClassDef(ClassDef object) {
				return createClassDefAdapter();
			}
			@Override
			public Adapter caseReturn(Return object) {
				return createReturnAdapter();
			}
			@Override
			public Adapter caseDelete(Delete object) {
				return createDeleteAdapter();
			}
			@Override
			public Adapter caseAssign(Assign object) {
				return createAssignAdapter();
			}
			@Override
			public Adapter caseTypeAlias(TypeAlias object) {
				return createTypeAliasAdapter();
			}
			@Override
			public Adapter caseAugAssign(AugAssign object) {
				return createAugAssignAdapter();
			}
			@Override
			public Adapter caseAnnAssign(AnnAssign object) {
				return createAnnAssignAdapter();
			}
			@Override
			public Adapter caseFor(For object) {
				return createForAdapter();
			}
			@Override
			public Adapter caseAsyncFor(AsyncFor object) {
				return createAsyncForAdapter();
			}
			@Override
			public Adapter caseWhile(While object) {
				return createWhileAdapter();
			}
			@Override
			public Adapter caseIf(If object) {
				return createIfAdapter();
			}
			@Override
			public Adapter caseWith(With object) {
				return createWithAdapter();
			}
			@Override
			public Adapter caseAsyncWith(AsyncWith object) {
				return createAsyncWithAdapter();
			}
			@Override
			public Adapter caseMatch(Match object) {
				return createMatchAdapter();
			}
			@Override
			public Adapter caseRaise(Raise object) {
				return createRaiseAdapter();
			}
			@Override
			public Adapter caseTry(Try object) {
				return createTryAdapter();
			}
			@Override
			public Adapter caseTryStar(TryStar object) {
				return createTryStarAdapter();
			}
			@Override
			public Adapter caseAssert(Assert object) {
				return createAssertAdapter();
			}
			@Override
			public Adapter caseImport(Import object) {
				return createImportAdapter();
			}
			@Override
			public Adapter caseImportFrom(ImportFrom object) {
				return createImportFromAdapter();
			}
			@Override
			public Adapter caseGlobal(Global object) {
				return createGlobalAdapter();
			}
			@Override
			public Adapter caseNonlocal(Nonlocal object) {
				return createNonlocalAdapter();
			}
			@Override
			public Adapter caseExpr(Expr object) {
				return createExprAdapter();
			}
			@Override
			public Adapter casePass(Pass object) {
				return createPassAdapter();
			}
			@Override
			public Adapter caseBreak(Break object) {
				return createBreakAdapter();
			}
			@Override
			public Adapter caseContinue(Continue object) {
				return createContinueAdapter();
			}
			@Override
			public Adapter caseBoolOp(BoolOp object) {
				return createBoolOpAdapter();
			}
			@Override
			public Adapter caseNamedExpr(NamedExpr object) {
				return createNamedExprAdapter();
			}
			@Override
			public Adapter caseBinOp(BinOp object) {
				return createBinOpAdapter();
			}
			@Override
			public Adapter caseUnaryOp(UnaryOp object) {
				return createUnaryOpAdapter();
			}
			@Override
			public Adapter caseLambda(Lambda object) {
				return createLambdaAdapter();
			}
			@Override
			public Adapter caseIfExp(IfExp object) {
				return createIfExpAdapter();
			}
			@Override
			public Adapter caseDict(Dict object) {
				return createDictAdapter();
			}
			@Override
			public Adapter caseSet(Set object) {
				return createSetAdapter();
			}
			@Override
			public Adapter caseListComp(ListComp object) {
				return createListCompAdapter();
			}
			@Override
			public Adapter caseSetComp(SetComp object) {
				return createSetCompAdapter();
			}
			@Override
			public Adapter caseDictComp(DictComp object) {
				return createDictCompAdapter();
			}
			@Override
			public Adapter caseGeneratorExp(GeneratorExp object) {
				return createGeneratorExpAdapter();
			}
			@Override
			public Adapter caseAwait(Await object) {
				return createAwaitAdapter();
			}
			@Override
			public Adapter caseYield(Yield object) {
				return createYieldAdapter();
			}
			@Override
			public Adapter caseYieldFrom(YieldFrom object) {
				return createYieldFromAdapter();
			}
			@Override
			public Adapter caseCompare(Compare object) {
				return createCompareAdapter();
			}
			@Override
			public Adapter caseCall(Call object) {
				return createCallAdapter();
			}
			@Override
			public Adapter caseFormattedValue(FormattedValue object) {
				return createFormattedValueAdapter();
			}
			@Override
			public Adapter caseInterpolation(Interpolation object) {
				return createInterpolationAdapter();
			}
			@Override
			public Adapter caseJoinedStr(JoinedStr object) {
				return createJoinedStrAdapter();
			}
			@Override
			public Adapter caseTemplateStr(TemplateStr object) {
				return createTemplateStrAdapter();
			}
			@Override
			public Adapter caseConstant(Constant object) {
				return createConstantAdapter();
			}
			@Override
			public Adapter caseAttribute(Attribute object) {
				return createAttributeAdapter();
			}
			@Override
			public Adapter caseSubscript(Subscript object) {
				return createSubscriptAdapter();
			}
			@Override
			public Adapter caseStarred(Starred object) {
				return createStarredAdapter();
			}
			@Override
			public Adapter caseName(Name object) {
				return createNameAdapter();
			}
			@Override
			public Adapter caseList(List object) {
				return createListAdapter();
			}
			@Override
			public Adapter caseTuple(Tuple object) {
				return createTupleAdapter();
			}
			@Override
			public Adapter caseSlice(Slice object) {
				return createSliceAdapter();
			}
			@Override
			public Adapter caseLoad(Load object) {
				return createLoadAdapter();
			}
			@Override
			public Adapter caseStore(Store object) {
				return createStoreAdapter();
			}
			@Override
			public Adapter caseDel(Del object) {
				return createDelAdapter();
			}
			@Override
			public Adapter caseAnd(And object) {
				return createAndAdapter();
			}
			@Override
			public Adapter caseOr(Or object) {
				return createOrAdapter();
			}
			@Override
			public Adapter caseAdd(Add object) {
				return createAddAdapter();
			}
			@Override
			public Adapter caseSub(Sub object) {
				return createSubAdapter();
			}
			@Override
			public Adapter caseMult(Mult object) {
				return createMultAdapter();
			}
			@Override
			public Adapter caseMatMult(MatMult object) {
				return createMatMultAdapter();
			}
			@Override
			public Adapter caseDiv(Div object) {
				return createDivAdapter();
			}
			@Override
			public Adapter caseModOp(ModOp object) {
				return createModOpAdapter();
			}
			@Override
			public Adapter casePow(Pow object) {
				return createPowAdapter();
			}
			@Override
			public Adapter caseLShift(LShift object) {
				return createLShiftAdapter();
			}
			@Override
			public Adapter caseRShift(RShift object) {
				return createRShiftAdapter();
			}
			@Override
			public Adapter caseBitOr(BitOr object) {
				return createBitOrAdapter();
			}
			@Override
			public Adapter caseBitXor(BitXor object) {
				return createBitXorAdapter();
			}
			@Override
			public Adapter caseBitAnd(BitAnd object) {
				return createBitAndAdapter();
			}
			@Override
			public Adapter caseFloorDiv(FloorDiv object) {
				return createFloorDivAdapter();
			}
			@Override
			public Adapter caseInvert(Invert object) {
				return createInvertAdapter();
			}
			@Override
			public Adapter caseNot(Not object) {
				return createNotAdapter();
			}
			@Override
			public Adapter caseUAdd(UAdd object) {
				return createUAddAdapter();
			}
			@Override
			public Adapter caseUSub(USub object) {
				return createUSubAdapter();
			}
			@Override
			public Adapter caseEq(Eq object) {
				return createEqAdapter();
			}
			@Override
			public Adapter caseNotEq(NotEq object) {
				return createNotEqAdapter();
			}
			@Override
			public Adapter caseLt(Lt object) {
				return createLtAdapter();
			}
			@Override
			public Adapter caseLtE(LtE object) {
				return createLtEAdapter();
			}
			@Override
			public Adapter caseGt(Gt object) {
				return createGtAdapter();
			}
			@Override
			public Adapter caseGtE(GtE object) {
				return createGtEAdapter();
			}
			@Override
			public Adapter caseIs(Is object) {
				return createIsAdapter();
			}
			@Override
			public Adapter caseIsNot(IsNot object) {
				return createIsNotAdapter();
			}
			@Override
			public Adapter caseIn(In object) {
				return createInAdapter();
			}
			@Override
			public Adapter caseNotIn(NotIn object) {
				return createNotInAdapter();
			}
			@Override
			public Adapter caseComprehension(Comprehension object) {
				return createComprehensionAdapter();
			}
			@Override
			public Adapter caseExcepthandler(Excepthandler object) {
				return createExcepthandlerAdapter();
			}
			@Override
			public Adapter caseArguments(Arguments object) {
				return createArgumentsAdapter();
			}
			@Override
			public Adapter caseArg(Arg object) {
				return createArgAdapter();
			}
			@Override
			public Adapter caseKeyword(Keyword object) {
				return createKeywordAdapter();
			}
			@Override
			public Adapter caseAlias(Alias object) {
				return createAliasAdapter();
			}
			@Override
			public Adapter caseWithItem(WithItem object) {
				return createWithItemAdapter();
			}
			@Override
			public Adapter caseMatchCase(MatchCase object) {
				return createMatchCaseAdapter();
			}
			@Override
			public Adapter caseMatchValue(MatchValue object) {
				return createMatchValueAdapter();
			}
			@Override
			public Adapter caseMatchSingleton(MatchSingleton object) {
				return createMatchSingletonAdapter();
			}
			@Override
			public Adapter caseMatchSequence(MatchSequence object) {
				return createMatchSequenceAdapter();
			}
			@Override
			public Adapter caseMatchMapping(MatchMapping object) {
				return createMatchMappingAdapter();
			}
			@Override
			public Adapter caseMatchClass(MatchClass object) {
				return createMatchClassAdapter();
			}
			@Override
			public Adapter caseMatchStar(MatchStar object) {
				return createMatchStarAdapter();
			}
			@Override
			public Adapter caseMatchAs(MatchAs object) {
				return createMatchAsAdapter();
			}
			@Override
			public Adapter caseMatchOr(MatchOr object) {
				return createMatchOrAdapter();
			}
			@Override
			public Adapter caseTypeVar(TypeVar object) {
				return createTypeVarAdapter();
			}
			@Override
			public Adapter caseParamSpec(ParamSpec object) {
				return createParamSpecAdapter();
			}
			@Override
			public Adapter caseTypeVarTuple(TypeVarTuple object) {
				return createTypeVarTupleAdapter();
			}
			@Override
			public Adapter caseTypeIgnore(TypeIgnore object) {
				return createTypeIgnoreAdapter();
			}
			@Override
			public Adapter defaultCase(EObject object) {
				return createEObjectAdapter();
			}
		};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject)target);
	}


	/**
	 * Creates a new adapter for an object of class '{@link pythonast.AST <em>AST</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.AST
	 * @generated
	 */
	public Adapter createASTAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.NamedElement <em>Named Element</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.NamedElement
	 * @generated
	 */
	public Adapter createNamedElementAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Mod <em>Mod</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Mod
	 * @generated
	 */
	public Adapter createModAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Stmt <em>Stmt</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Stmt
	 * @generated
	 */
	public Adapter createStmtAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ExpressionBase <em>Expression Base</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ExpressionBase
	 * @generated
	 */
	public Adapter createExpressionBaseAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ExprContext <em>Expr Context</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ExprContext
	 * @generated
	 */
	public Adapter createExprContextAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.BoolOpKind <em>Bool Op Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.BoolOpKind
	 * @generated
	 */
	public Adapter createBoolOpKindAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.OperatorKind <em>Operator Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.OperatorKind
	 * @generated
	 */
	public Adapter createOperatorKindAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.UnaryOpKind <em>Unary Op Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.UnaryOpKind
	 * @generated
	 */
	public Adapter createUnaryOpKindAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.CmpOpKind <em>Cmp Op Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.CmpOpKind
	 * @generated
	 */
	public Adapter createCmpOpKindAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ExcepthandlerBase <em>Excepthandler Base</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ExcepthandlerBase
	 * @generated
	 */
	public Adapter createExcepthandlerBaseAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.PatternBase <em>Pattern Base</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.PatternBase
	 * @generated
	 */
	public Adapter createPatternBaseAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.TypeParamBase <em>Type Param Base</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.TypeParamBase
	 * @generated
	 */
	public Adapter createTypeParamBaseAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Module <em>Module</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Module
	 * @generated
	 */
	public Adapter createModuleAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Interactive <em>Interactive</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Interactive
	 * @generated
	 */
	public Adapter createInteractiveAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Expression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Expression
	 * @generated
	 */
	public Adapter createExpressionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.FunctionType <em>Function Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.FunctionType
	 * @generated
	 */
	public Adapter createFunctionTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.FunctionDef <em>Function Def</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.FunctionDef
	 * @generated
	 */
	public Adapter createFunctionDefAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.AsyncFunctionDef <em>Async Function Def</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.AsyncFunctionDef
	 * @generated
	 */
	public Adapter createAsyncFunctionDefAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ClassDef <em>Class Def</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ClassDef
	 * @generated
	 */
	public Adapter createClassDefAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Return <em>Return</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Return
	 * @generated
	 */
	public Adapter createReturnAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Delete <em>Delete</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Delete
	 * @generated
	 */
	public Adapter createDeleteAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Assign <em>Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Assign
	 * @generated
	 */
	public Adapter createAssignAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.TypeAlias <em>Type Alias</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.TypeAlias
	 * @generated
	 */
	public Adapter createTypeAliasAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.AugAssign <em>Aug Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.AugAssign
	 * @generated
	 */
	public Adapter createAugAssignAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.AnnAssign <em>Ann Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.AnnAssign
	 * @generated
	 */
	public Adapter createAnnAssignAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.For <em>For</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.For
	 * @generated
	 */
	public Adapter createForAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.AsyncFor <em>Async For</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.AsyncFor
	 * @generated
	 */
	public Adapter createAsyncForAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.While <em>While</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.While
	 * @generated
	 */
	public Adapter createWhileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.If <em>If</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.If
	 * @generated
	 */
	public Adapter createIfAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.With <em>With</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.With
	 * @generated
	 */
	public Adapter createWithAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.AsyncWith <em>Async With</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.AsyncWith
	 * @generated
	 */
	public Adapter createAsyncWithAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Match <em>Match</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Match
	 * @generated
	 */
	public Adapter createMatchAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Raise <em>Raise</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Raise
	 * @generated
	 */
	public Adapter createRaiseAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Try <em>Try</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Try
	 * @generated
	 */
	public Adapter createTryAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.TryStar <em>Try Star</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.TryStar
	 * @generated
	 */
	public Adapter createTryStarAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Assert <em>Assert</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Assert
	 * @generated
	 */
	public Adapter createAssertAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Import <em>Import</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Import
	 * @generated
	 */
	public Adapter createImportAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ImportFrom <em>Import From</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ImportFrom
	 * @generated
	 */
	public Adapter createImportFromAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Global <em>Global</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Global
	 * @generated
	 */
	public Adapter createGlobalAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Nonlocal <em>Nonlocal</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Nonlocal
	 * @generated
	 */
	public Adapter createNonlocalAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Expr <em>Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Expr
	 * @generated
	 */
	public Adapter createExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Pass <em>Pass</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Pass
	 * @generated
	 */
	public Adapter createPassAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Break <em>Break</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Break
	 * @generated
	 */
	public Adapter createBreakAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Continue <em>Continue</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Continue
	 * @generated
	 */
	public Adapter createContinueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.BoolOp <em>Bool Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.BoolOp
	 * @generated
	 */
	public Adapter createBoolOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.NamedExpr <em>Named Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.NamedExpr
	 * @generated
	 */
	public Adapter createNamedExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.BinOp <em>Bin Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.BinOp
	 * @generated
	 */
	public Adapter createBinOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.UnaryOp <em>Unary Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.UnaryOp
	 * @generated
	 */
	public Adapter createUnaryOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Lambda <em>Lambda</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Lambda
	 * @generated
	 */
	public Adapter createLambdaAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.IfExp <em>If Exp</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.IfExp
	 * @generated
	 */
	public Adapter createIfExpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Dict <em>Dict</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Dict
	 * @generated
	 */
	public Adapter createDictAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Set <em>Set</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Set
	 * @generated
	 */
	public Adapter createSetAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ListComp <em>List Comp</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ListComp
	 * @generated
	 */
	public Adapter createListCompAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.SetComp <em>Set Comp</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.SetComp
	 * @generated
	 */
	public Adapter createSetCompAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.DictComp <em>Dict Comp</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.DictComp
	 * @generated
	 */
	public Adapter createDictCompAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.GeneratorExp <em>Generator Exp</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.GeneratorExp
	 * @generated
	 */
	public Adapter createGeneratorExpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Await <em>Await</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Await
	 * @generated
	 */
	public Adapter createAwaitAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Yield <em>Yield</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Yield
	 * @generated
	 */
	public Adapter createYieldAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.YieldFrom <em>Yield From</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.YieldFrom
	 * @generated
	 */
	public Adapter createYieldFromAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Compare <em>Compare</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Compare
	 * @generated
	 */
	public Adapter createCompareAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Call <em>Call</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Call
	 * @generated
	 */
	public Adapter createCallAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.FormattedValue <em>Formatted Value</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.FormattedValue
	 * @generated
	 */
	public Adapter createFormattedValueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Interpolation <em>Interpolation</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Interpolation
	 * @generated
	 */
	public Adapter createInterpolationAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.JoinedStr <em>Joined Str</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.JoinedStr
	 * @generated
	 */
	public Adapter createJoinedStrAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.TemplateStr <em>Template Str</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.TemplateStr
	 * @generated
	 */
	public Adapter createTemplateStrAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Constant <em>Constant</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Constant
	 * @generated
	 */
	public Adapter createConstantAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Attribute <em>Attribute</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Attribute
	 * @generated
	 */
	public Adapter createAttributeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Subscript <em>Subscript</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Subscript
	 * @generated
	 */
	public Adapter createSubscriptAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Starred <em>Starred</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Starred
	 * @generated
	 */
	public Adapter createStarredAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Name <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Name
	 * @generated
	 */
	public Adapter createNameAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.List <em>List</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.List
	 * @generated
	 */
	public Adapter createListAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Tuple <em>Tuple</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Tuple
	 * @generated
	 */
	public Adapter createTupleAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Slice <em>Slice</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Slice
	 * @generated
	 */
	public Adapter createSliceAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Load <em>Load</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Load
	 * @generated
	 */
	public Adapter createLoadAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Store <em>Store</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Store
	 * @generated
	 */
	public Adapter createStoreAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Del <em>Del</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Del
	 * @generated
	 */
	public Adapter createDelAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.And <em>And</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.And
	 * @generated
	 */
	public Adapter createAndAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Or <em>Or</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Or
	 * @generated
	 */
	public Adapter createOrAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Add <em>Add</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Add
	 * @generated
	 */
	public Adapter createAddAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Sub <em>Sub</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Sub
	 * @generated
	 */
	public Adapter createSubAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Mult <em>Mult</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Mult
	 * @generated
	 */
	public Adapter createMultAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatMult <em>Mat Mult</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatMult
	 * @generated
	 */
	public Adapter createMatMultAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Div <em>Div</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Div
	 * @generated
	 */
	public Adapter createDivAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ModOp <em>Mod Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ModOp
	 * @generated
	 */
	public Adapter createModOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Pow <em>Pow</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Pow
	 * @generated
	 */
	public Adapter createPowAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.LShift <em>LShift</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.LShift
	 * @generated
	 */
	public Adapter createLShiftAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.RShift <em>RShift</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.RShift
	 * @generated
	 */
	public Adapter createRShiftAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.BitOr <em>Bit Or</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.BitOr
	 * @generated
	 */
	public Adapter createBitOrAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.BitXor <em>Bit Xor</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.BitXor
	 * @generated
	 */
	public Adapter createBitXorAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.BitAnd <em>Bit And</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.BitAnd
	 * @generated
	 */
	public Adapter createBitAndAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.FloorDiv <em>Floor Div</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.FloorDiv
	 * @generated
	 */
	public Adapter createFloorDivAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Invert <em>Invert</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Invert
	 * @generated
	 */
	public Adapter createInvertAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Not <em>Not</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Not
	 * @generated
	 */
	public Adapter createNotAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.UAdd <em>UAdd</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.UAdd
	 * @generated
	 */
	public Adapter createUAddAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.USub <em>USub</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.USub
	 * @generated
	 */
	public Adapter createUSubAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Eq <em>Eq</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Eq
	 * @generated
	 */
	public Adapter createEqAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.NotEq <em>Not Eq</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.NotEq
	 * @generated
	 */
	public Adapter createNotEqAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Lt <em>Lt</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Lt
	 * @generated
	 */
	public Adapter createLtAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.LtE <em>Lt E</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.LtE
	 * @generated
	 */
	public Adapter createLtEAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Gt <em>Gt</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Gt
	 * @generated
	 */
	public Adapter createGtAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.GtE <em>Gt E</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.GtE
	 * @generated
	 */
	public Adapter createGtEAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Is <em>Is</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Is
	 * @generated
	 */
	public Adapter createIsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.IsNot <em>Is Not</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.IsNot
	 * @generated
	 */
	public Adapter createIsNotAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.In <em>In</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.In
	 * @generated
	 */
	public Adapter createInAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.NotIn <em>Not In</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.NotIn
	 * @generated
	 */
	public Adapter createNotInAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Comprehension <em>Comprehension</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Comprehension
	 * @generated
	 */
	public Adapter createComprehensionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Excepthandler <em>Excepthandler</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Excepthandler
	 * @generated
	 */
	public Adapter createExcepthandlerAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Arguments <em>Arguments</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Arguments
	 * @generated
	 */
	public Adapter createArgumentsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Arg <em>Arg</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Arg
	 * @generated
	 */
	public Adapter createArgAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Keyword <em>Keyword</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Keyword
	 * @generated
	 */
	public Adapter createKeywordAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.Alias <em>Alias</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.Alias
	 * @generated
	 */
	public Adapter createAliasAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.WithItem <em>With Item</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.WithItem
	 * @generated
	 */
	public Adapter createWithItemAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchCase <em>Match Case</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchCase
	 * @generated
	 */
	public Adapter createMatchCaseAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchValue <em>Match Value</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchValue
	 * @generated
	 */
	public Adapter createMatchValueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchSingleton <em>Match Singleton</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchSingleton
	 * @generated
	 */
	public Adapter createMatchSingletonAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchSequence <em>Match Sequence</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchSequence
	 * @generated
	 */
	public Adapter createMatchSequenceAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchMapping <em>Match Mapping</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchMapping
	 * @generated
	 */
	public Adapter createMatchMappingAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchClass <em>Match Class</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchClass
	 * @generated
	 */
	public Adapter createMatchClassAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchStar <em>Match Star</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchStar
	 * @generated
	 */
	public Adapter createMatchStarAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchAs <em>Match As</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchAs
	 * @generated
	 */
	public Adapter createMatchAsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.MatchOr <em>Match Or</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.MatchOr
	 * @generated
	 */
	public Adapter createMatchOrAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.TypeVar <em>Type Var</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.TypeVar
	 * @generated
	 */
	public Adapter createTypeVarAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.ParamSpec <em>Param Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.ParamSpec
	 * @generated
	 */
	public Adapter createParamSpecAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.TypeVarTuple <em>Type Var Tuple</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.TypeVarTuple
	 * @generated
	 */
	public Adapter createTypeVarTupleAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link pythonast.TypeIgnore <em>Type Ignore</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see pythonast.TypeIgnore
	 * @generated
	 */
	public Adapter createTypeIgnoreAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //PythonastAdapterFactory

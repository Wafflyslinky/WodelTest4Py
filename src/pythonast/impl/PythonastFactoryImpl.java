/**
 */
package pythonast.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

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
import pythonast.Break;
import pythonast.Call;
import pythonast.ClassDef;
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
import pythonast.Expr;
import pythonast.Expression;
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
import pythonast.ModOp;
import pythonast.Mult;
import pythonast.Name;
import pythonast.NamedExpr;
import pythonast.Nonlocal;
import pythonast.Not;
import pythonast.NotEq;
import pythonast.NotIn;
import pythonast.Or;
import pythonast.ParamSpec;
import pythonast.Pass;
import pythonast.Pow;
import pythonast.PythonastFactory;
import pythonast.PythonastPackage;
import pythonast.RShift;
import pythonast.Raise;
import pythonast.Return;
import pythonast.Set;
import pythonast.SetComp;
import pythonast.Slice;
import pythonast.Starred;
import pythonast.Store;
import pythonast.Sub;
import pythonast.Subscript;
import pythonast.TemplateStr;
import pythonast.Try;
import pythonast.TryStar;
import pythonast.Tuple;
import pythonast.TypeAlias;
import pythonast.TypeIgnore;
import pythonast.TypeVar;
import pythonast.TypeVarTuple;
import pythonast.UAdd;
import pythonast.USub;
import pythonast.UnaryOp;
import pythonast.While;
import pythonast.With;
import pythonast.WithItem;
import pythonast.Yield;
import pythonast.YieldFrom;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class PythonastFactoryImpl extends EFactoryImpl implements PythonastFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static PythonastFactory init() {
		try {
			PythonastFactory thePythonastFactory = (PythonastFactory)EPackage.Registry.INSTANCE.getEFactory(PythonastPackage.eNS_URI);
			if (thePythonastFactory != null) {
				return thePythonastFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new PythonastFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PythonastFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case PythonastPackage.MODULE: return createModule();
			case PythonastPackage.INTERACTIVE: return createInteractive();
			case PythonastPackage.EXPRESSION: return createExpression();
			case PythonastPackage.FUNCTION_TYPE: return createFunctionType();
			case PythonastPackage.FUNCTION_DEF: return createFunctionDef();
			case PythonastPackage.ASYNC_FUNCTION_DEF: return createAsyncFunctionDef();
			case PythonastPackage.CLASS_DEF: return createClassDef();
			case PythonastPackage.RETURN: return createReturn();
			case PythonastPackage.DELETE: return createDelete();
			case PythonastPackage.ASSIGN: return createAssign();
			case PythonastPackage.TYPE_ALIAS: return createTypeAlias();
			case PythonastPackage.AUG_ASSIGN: return createAugAssign();
			case PythonastPackage.ANN_ASSIGN: return createAnnAssign();
			case PythonastPackage.FOR: return createFor();
			case PythonastPackage.ASYNC_FOR: return createAsyncFor();
			case PythonastPackage.WHILE: return createWhile();
			case PythonastPackage.IF: return createIf();
			case PythonastPackage.WITH: return createWith();
			case PythonastPackage.ASYNC_WITH: return createAsyncWith();
			case PythonastPackage.MATCH: return createMatch();
			case PythonastPackage.RAISE: return createRaise();
			case PythonastPackage.TRY: return createTry();
			case PythonastPackage.TRY_STAR: return createTryStar();
			case PythonastPackage.ASSERT: return createAssert();
			case PythonastPackage.IMPORT: return createImport();
			case PythonastPackage.IMPORT_FROM: return createImportFrom();
			case PythonastPackage.GLOBAL: return createGlobal();
			case PythonastPackage.NONLOCAL: return createNonlocal();
			case PythonastPackage.EXPR: return createExpr();
			case PythonastPackage.PASS: return createPass();
			case PythonastPackage.BREAK: return createBreak();
			case PythonastPackage.CONTINUE: return createContinue();
			case PythonastPackage.BOOL_OP: return createBoolOp();
			case PythonastPackage.NAMED_EXPR: return createNamedExpr();
			case PythonastPackage.BIN_OP: return createBinOp();
			case PythonastPackage.UNARY_OP: return createUnaryOp();
			case PythonastPackage.LAMBDA: return createLambda();
			case PythonastPackage.IF_EXP: return createIfExp();
			case PythonastPackage.DICT: return createDict();
			case PythonastPackage.SET: return createSet();
			case PythonastPackage.LIST_COMP: return createListComp();
			case PythonastPackage.SET_COMP: return createSetComp();
			case PythonastPackage.DICT_COMP: return createDictComp();
			case PythonastPackage.GENERATOR_EXP: return createGeneratorExp();
			case PythonastPackage.AWAIT: return createAwait();
			case PythonastPackage.YIELD: return createYield();
			case PythonastPackage.YIELD_FROM: return createYieldFrom();
			case PythonastPackage.COMPARE: return createCompare();
			case PythonastPackage.CALL: return createCall();
			case PythonastPackage.FORMATTED_VALUE: return createFormattedValue();
			case PythonastPackage.INTERPOLATION: return createInterpolation();
			case PythonastPackage.JOINED_STR: return createJoinedStr();
			case PythonastPackage.TEMPLATE_STR: return createTemplateStr();
			case PythonastPackage.CONSTANT: return createConstant();
			case PythonastPackage.ATTRIBUTE: return createAttribute();
			case PythonastPackage.SUBSCRIPT: return createSubscript();
			case PythonastPackage.STARRED: return createStarred();
			case PythonastPackage.NAME: return createName();
			case PythonastPackage.LIST: return createList();
			case PythonastPackage.TUPLE: return createTuple();
			case PythonastPackage.SLICE: return createSlice();
			case PythonastPackage.LOAD: return createLoad();
			case PythonastPackage.STORE: return createStore();
			case PythonastPackage.DEL: return createDel();
			case PythonastPackage.AND: return createAnd();
			case PythonastPackage.OR: return createOr();
			case PythonastPackage.ADD: return createAdd();
			case PythonastPackage.SUB: return createSub();
			case PythonastPackage.MULT: return createMult();
			case PythonastPackage.MAT_MULT: return createMatMult();
			case PythonastPackage.DIV: return createDiv();
			case PythonastPackage.MOD_OP: return createModOp();
			case PythonastPackage.POW: return createPow();
			case PythonastPackage.LSHIFT: return createLShift();
			case PythonastPackage.RSHIFT: return createRShift();
			case PythonastPackage.BIT_OR: return createBitOr();
			case PythonastPackage.BIT_XOR: return createBitXor();
			case PythonastPackage.BIT_AND: return createBitAnd();
			case PythonastPackage.FLOOR_DIV: return createFloorDiv();
			case PythonastPackage.INVERT: return createInvert();
			case PythonastPackage.NOT: return createNot();
			case PythonastPackage.UADD: return createUAdd();
			case PythonastPackage.USUB: return createUSub();
			case PythonastPackage.EQ: return createEq();
			case PythonastPackage.NOT_EQ: return createNotEq();
			case PythonastPackage.LT: return createLt();
			case PythonastPackage.LT_E: return createLtE();
			case PythonastPackage.GT: return createGt();
			case PythonastPackage.GT_E: return createGtE();
			case PythonastPackage.IS: return createIs();
			case PythonastPackage.IS_NOT: return createIsNot();
			case PythonastPackage.IN: return createIn();
			case PythonastPackage.NOT_IN: return createNotIn();
			case PythonastPackage.COMPREHENSION: return createComprehension();
			case PythonastPackage.EXCEPTHANDLER: return createExcepthandler();
			case PythonastPackage.ARGUMENTS: return createArguments();
			case PythonastPackage.ARG: return createArg();
			case PythonastPackage.KEYWORD: return createKeyword();
			case PythonastPackage.ALIAS: return createAlias();
			case PythonastPackage.WITH_ITEM: return createWithItem();
			case PythonastPackage.MATCH_CASE: return createMatchCase();
			case PythonastPackage.MATCH_VALUE: return createMatchValue();
			case PythonastPackage.MATCH_SINGLETON: return createMatchSingleton();
			case PythonastPackage.MATCH_SEQUENCE: return createMatchSequence();
			case PythonastPackage.MATCH_MAPPING: return createMatchMapping();
			case PythonastPackage.MATCH_CLASS: return createMatchClass();
			case PythonastPackage.MATCH_STAR: return createMatchStar();
			case PythonastPackage.MATCH_AS: return createMatchAs();
			case PythonastPackage.MATCH_OR: return createMatchOr();
			case PythonastPackage.TYPE_VAR: return createTypeVar();
			case PythonastPackage.PARAM_SPEC: return createParamSpec();
			case PythonastPackage.TYPE_VAR_TUPLE: return createTypeVarTuple();
			case PythonastPackage.TYPE_IGNORE: return createTypeIgnore();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case PythonastPackage.CONSTANT_VALUE:
				return createConstantValueFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case PythonastPackage.CONSTANT_VALUE:
				return convertConstantValueToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public pythonast.Module createModule() {
		ModuleImpl module = new ModuleImpl();
		return module;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Interactive createInteractive() {
		InteractiveImpl interactive = new InteractiveImpl();
		return interactive;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Expression createExpression() {
		ExpressionImpl expression = new ExpressionImpl();
		return expression;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FunctionType createFunctionType() {
		FunctionTypeImpl functionType = new FunctionTypeImpl();
		return functionType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FunctionDef createFunctionDef() {
		FunctionDefImpl functionDef = new FunctionDefImpl();
		return functionDef;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AsyncFunctionDef createAsyncFunctionDef() {
		AsyncFunctionDefImpl asyncFunctionDef = new AsyncFunctionDefImpl();
		return asyncFunctionDef;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ClassDef createClassDef() {
		ClassDefImpl classDef = new ClassDefImpl();
		return classDef;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Return createReturn() {
		ReturnImpl return_ = new ReturnImpl();
		return return_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Delete createDelete() {
		DeleteImpl delete = new DeleteImpl();
		return delete;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Assign createAssign() {
		AssignImpl assign = new AssignImpl();
		return assign;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TypeAlias createTypeAlias() {
		TypeAliasImpl typeAlias = new TypeAliasImpl();
		return typeAlias;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AugAssign createAugAssign() {
		AugAssignImpl augAssign = new AugAssignImpl();
		return augAssign;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AnnAssign createAnnAssign() {
		AnnAssignImpl annAssign = new AnnAssignImpl();
		return annAssign;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public For createFor() {
		ForImpl for_ = new ForImpl();
		return for_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AsyncFor createAsyncFor() {
		AsyncForImpl asyncFor = new AsyncForImpl();
		return asyncFor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public While createWhile() {
		WhileImpl while_ = new WhileImpl();
		return while_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public If createIf() {
		IfImpl if_ = new IfImpl();
		return if_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public With createWith() {
		WithImpl with = new WithImpl();
		return with;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AsyncWith createAsyncWith() {
		AsyncWithImpl asyncWith = new AsyncWithImpl();
		return asyncWith;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Match createMatch() {
		MatchImpl match = new MatchImpl();
		return match;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Raise createRaise() {
		RaiseImpl raise = new RaiseImpl();
		return raise;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Try createTry() {
		TryImpl try_ = new TryImpl();
		return try_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TryStar createTryStar() {
		TryStarImpl tryStar = new TryStarImpl();
		return tryStar;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Assert createAssert() {
		AssertImpl assert_ = new AssertImpl();
		return assert_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Import createImport() {
		ImportImpl import_ = new ImportImpl();
		return import_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ImportFrom createImportFrom() {
		ImportFromImpl importFrom = new ImportFromImpl();
		return importFrom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Global createGlobal() {
		GlobalImpl global = new GlobalImpl();
		return global;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Nonlocal createNonlocal() {
		NonlocalImpl nonlocal = new NonlocalImpl();
		return nonlocal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Expr createExpr() {
		ExprImpl expr = new ExprImpl();
		return expr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Pass createPass() {
		PassImpl pass = new PassImpl();
		return pass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Break createBreak() {
		BreakImpl break_ = new BreakImpl();
		return break_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Continue createContinue() {
		ContinueImpl continue_ = new ContinueImpl();
		return continue_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BoolOp createBoolOp() {
		BoolOpImpl boolOp = new BoolOpImpl();
		return boolOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NamedExpr createNamedExpr() {
		NamedExprImpl namedExpr = new NamedExprImpl();
		return namedExpr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BinOp createBinOp() {
		BinOpImpl binOp = new BinOpImpl();
		return binOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public UnaryOp createUnaryOp() {
		UnaryOpImpl unaryOp = new UnaryOpImpl();
		return unaryOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Lambda createLambda() {
		LambdaImpl lambda = new LambdaImpl();
		return lambda;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public IfExp createIfExp() {
		IfExpImpl ifExp = new IfExpImpl();
		return ifExp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Dict createDict() {
		DictImpl dict = new DictImpl();
		return dict;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Set createSet() {
		SetImpl set = new SetImpl();
		return set;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ListComp createListComp() {
		ListCompImpl listComp = new ListCompImpl();
		return listComp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SetComp createSetComp() {
		SetCompImpl setComp = new SetCompImpl();
		return setComp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DictComp createDictComp() {
		DictCompImpl dictComp = new DictCompImpl();
		return dictComp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GeneratorExp createGeneratorExp() {
		GeneratorExpImpl generatorExp = new GeneratorExpImpl();
		return generatorExp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Await createAwait() {
		AwaitImpl await = new AwaitImpl();
		return await;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Yield createYield() {
		YieldImpl yield = new YieldImpl();
		return yield;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public YieldFrom createYieldFrom() {
		YieldFromImpl yieldFrom = new YieldFromImpl();
		return yieldFrom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Compare createCompare() {
		CompareImpl compare = new CompareImpl();
		return compare;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Call createCall() {
		CallImpl call = new CallImpl();
		return call;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FormattedValue createFormattedValue() {
		FormattedValueImpl formattedValue = new FormattedValueImpl();
		return formattedValue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Interpolation createInterpolation() {
		InterpolationImpl interpolation = new InterpolationImpl();
		return interpolation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public JoinedStr createJoinedStr() {
		JoinedStrImpl joinedStr = new JoinedStrImpl();
		return joinedStr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TemplateStr createTemplateStr() {
		TemplateStrImpl templateStr = new TemplateStrImpl();
		return templateStr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Constant createConstant() {
		ConstantImpl constant = new ConstantImpl();
		return constant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Attribute createAttribute() {
		AttributeImpl attribute = new AttributeImpl();
		return attribute;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Subscript createSubscript() {
		SubscriptImpl subscript = new SubscriptImpl();
		return subscript;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Starred createStarred() {
		StarredImpl starred = new StarredImpl();
		return starred;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Name createName() {
		NameImpl name = new NameImpl();
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List createList() {
		ListImpl list = new ListImpl();
		return list;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Tuple createTuple() {
		TupleImpl tuple = new TupleImpl();
		return tuple;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Slice createSlice() {
		SliceImpl slice = new SliceImpl();
		return slice;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Load createLoad() {
		LoadImpl load = new LoadImpl();
		return load;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Store createStore() {
		StoreImpl store = new StoreImpl();
		return store;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Del createDel() {
		DelImpl del = new DelImpl();
		return del;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public And createAnd() {
		AndImpl and = new AndImpl();
		return and;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Or createOr() {
		OrImpl or = new OrImpl();
		return or;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Add createAdd() {
		AddImpl add = new AddImpl();
		return add;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Sub createSub() {
		SubImpl sub = new SubImpl();
		return sub;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Mult createMult() {
		MultImpl mult = new MultImpl();
		return mult;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatMult createMatMult() {
		MatMultImpl matMult = new MatMultImpl();
		return matMult;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Div createDiv() {
		DivImpl div = new DivImpl();
		return div;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ModOp createModOp() {
		ModOpImpl modOp = new ModOpImpl();
		return modOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Pow createPow() {
		PowImpl pow = new PowImpl();
		return pow;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LShift createLShift() {
		LShiftImpl lShift = new LShiftImpl();
		return lShift;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RShift createRShift() {
		RShiftImpl rShift = new RShiftImpl();
		return rShift;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BitOr createBitOr() {
		BitOrImpl bitOr = new BitOrImpl();
		return bitOr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BitXor createBitXor() {
		BitXorImpl bitXor = new BitXorImpl();
		return bitXor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BitAnd createBitAnd() {
		BitAndImpl bitAnd = new BitAndImpl();
		return bitAnd;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FloorDiv createFloorDiv() {
		FloorDivImpl floorDiv = new FloorDivImpl();
		return floorDiv;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Invert createInvert() {
		InvertImpl invert = new InvertImpl();
		return invert;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Not createNot() {
		NotImpl not = new NotImpl();
		return not;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public UAdd createUAdd() {
		UAddImpl uAdd = new UAddImpl();
		return uAdd;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public USub createUSub() {
		USubImpl uSub = new USubImpl();
		return uSub;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Eq createEq() {
		EqImpl eq = new EqImpl();
		return eq;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotEq createNotEq() {
		NotEqImpl notEq = new NotEqImpl();
		return notEq;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Lt createLt() {
		LtImpl lt = new LtImpl();
		return lt;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LtE createLtE() {
		LtEImpl ltE = new LtEImpl();
		return ltE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Gt createGt() {
		GtImpl gt = new GtImpl();
		return gt;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GtE createGtE() {
		GtEImpl gtE = new GtEImpl();
		return gtE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Is createIs() {
		IsImpl is = new IsImpl();
		return is;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public IsNot createIsNot() {
		IsNotImpl isNot = new IsNotImpl();
		return isNot;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public In createIn() {
		InImpl in = new InImpl();
		return in;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotIn createNotIn() {
		NotInImpl notIn = new NotInImpl();
		return notIn;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Comprehension createComprehension() {
		ComprehensionImpl comprehension = new ComprehensionImpl();
		return comprehension;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Excepthandler createExcepthandler() {
		ExcepthandlerImpl excepthandler = new ExcepthandlerImpl();
		return excepthandler;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Arguments createArguments() {
		ArgumentsImpl arguments = new ArgumentsImpl();
		return arguments;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Arg createArg() {
		ArgImpl arg = new ArgImpl();
		return arg;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Keyword createKeyword() {
		KeywordImpl keyword = new KeywordImpl();
		return keyword;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Alias createAlias() {
		AliasImpl alias = new AliasImpl();
		return alias;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public WithItem createWithItem() {
		WithItemImpl withItem = new WithItemImpl();
		return withItem;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchCase createMatchCase() {
		MatchCaseImpl matchCase = new MatchCaseImpl();
		return matchCase;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchValue createMatchValue() {
		MatchValueImpl matchValue = new MatchValueImpl();
		return matchValue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchSingleton createMatchSingleton() {
		MatchSingletonImpl matchSingleton = new MatchSingletonImpl();
		return matchSingleton;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchSequence createMatchSequence() {
		MatchSequenceImpl matchSequence = new MatchSequenceImpl();
		return matchSequence;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchMapping createMatchMapping() {
		MatchMappingImpl matchMapping = new MatchMappingImpl();
		return matchMapping;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchClass createMatchClass() {
		MatchClassImpl matchClass = new MatchClassImpl();
		return matchClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchStar createMatchStar() {
		MatchStarImpl matchStar = new MatchStarImpl();
		return matchStar;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchAs createMatchAs() {
		MatchAsImpl matchAs = new MatchAsImpl();
		return matchAs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MatchOr createMatchOr() {
		MatchOrImpl matchOr = new MatchOrImpl();
		return matchOr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TypeVar createTypeVar() {
		TypeVarImpl typeVar = new TypeVarImpl();
		return typeVar;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ParamSpec createParamSpec() {
		ParamSpecImpl paramSpec = new ParamSpecImpl();
		return paramSpec;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TypeVarTuple createTypeVarTuple() {
		TypeVarTupleImpl typeVarTuple = new TypeVarTupleImpl();
		return typeVarTuple;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TypeIgnore createTypeIgnore() {
		TypeIgnoreImpl typeIgnore = new TypeIgnoreImpl();
		return typeIgnore;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String createConstantValueFromString(EDataType eDataType, String initialValue) {
		return (String)super.createFromString(eDataType, initialValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertConstantValueToString(EDataType eDataType, Object instanceValue) {
		return super.convertToString(eDataType, instanceValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PythonastPackage getPythonastPackage() {
		return (PythonastPackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static PythonastPackage getPackage() {
		return PythonastPackage.eINSTANCE;
	}

} //PythonastFactoryImpl

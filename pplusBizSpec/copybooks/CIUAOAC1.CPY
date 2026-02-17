000100*& DOS 01
000200*01  AGENT-COMMISSION-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*                                                                *
000900* ENH1.5   KLP  10/30/2002  DATA INTEGRITY                       *
001000* ENH737   PAT  06/15/2004  DISTRIBUTION TABLES, ADDITIONAL      *
001100*                           ACCOUNTS AND ACCOUNT POSTING PROCESS.*
001110* ESM061   0955 11/03/2004  VESTING AND REVERSION OPTIONS AND    *
001120*                           RULES ENHANCEMENT.                   *
001130* ENH953        2009        REPORTS & DASHBOARD                  *
      * 52144    SHK  05/25/2006  ADD VESTING PERCENTAGE OPTIONS       *   52144
C55964* 55964  CNOKC3 09/23       DSS C-CYCLE CONSOLIDATION            *
001200*================================================================*
001300     05  AGENT-COMMISSION-DATA.
001400         10  AGENT-COMMISSION-KEY.
001500             15  COMPANY-CODE                 PIC X(03).
001600             15  COMMISSION-AGENT-NUMBER.
001700                 20  AGENT-ID                 PIC X(10).
001800                 20  AGENT-PROFILE            PIC X(03).
001900             15  TERMINATION-DATE.
002000                 20  TERMINATION-YYYY         PIC 9(04).
002100                 20  TERMINATION-MM           PIC 9(02).
002200                 20  TERMINATION-DD           PIC 9(02).
002210             15  TERMINATION-DATE-R           REDEFINES
002220                 TERMINATION-DATE             PIC 9(08).
002230         10  ACR-TEMPLATE-INFORMATION.                            ENH669
002240             15  TEMPLATE-ID                  PIC X(10).          ENH669
002300         10  LAST-CHANGE-OPERATOR             PIC X(08).
002400         10  LAST-CHANGE-DATE.
002500             15  LAST-CHANGE-YYYY             PIC 9(04).
002600             15  LAST-CHANGE-MM               PIC 9(02).
002700             15  LAST-CHANGE-DD               PIC 9(02).
002710         10  LAST-CHANGE-DATE-R               REDEFINES
002720             LAST-CHANGE-DATE                 PIC 9(08).
002800         10  EFFECTIVE-DATE.
002900             15  EFFECTIVE-YYYY               PIC 9(04).
003000             15  EFFECTIVE-MM                 PIC 9(02).
003100             15  EFFECTIVE-DD                 PIC 9(02).
003110         10  EFFECTIVE-DATE-R                 REDEFINES
003120             EFFECTIVE-DATE                   PIC 9(08).
003200         10  HIERARCHY-LEVEL                  PIC 9(02).
003300         10  FILLER-1                         PIC X(01).
003400         10  CONTRACT-TYPE-CODE               PIC X(06).
003500         10  ADVANCE-PLAN-CODE                PIC X(06).
003600         10  REVERT-LEVEL                     PIC 9(02).
003700         10  REVERSION-CODE                   PIC X(01).
003800             88  REVERSION-NOT-INDICATED      VALUE ' '.
003900             88  USE-VALUE-IN-REVERT-LEVEL    VALUE 'L'.
004000             88  PAY-NEXT-LEVEL-IN-HIERARCHY  VALUE 'N'.
004100             88  PAY-THE-HOME-OFFICE          VALUE 'H'.
004110             88  REVERT-TO-SELF               VALUE 'S'.
004120             88  REVERT-OTHER                 VALUE 'O'.          ESM061
      *** SHK *** 05/25/2006 ************************ START ***********    52144
                   88  REVERT-OTHER-50-PCT          VALUE '5'.             52144
                   88  REVERT-OTHER-80-PCT          VALUE '8'.             52144
      *** SHK *** 05/25/2006 ************************ END   ***********    52144
004200         10  USER-AREA-1                      PIC X(60).
004300         10  USER-AREA-2                      PIC X(60).
004400         10  REFERRAL-FEE-IND                 PIC X(01).
004500             88  REFERRAL-FEE                 VALUE 'Y'.
004600         10  NET-COMMISSION-IND               PIC X.
004700             88  ELIGIBLE-TO-RETAIN           VALUE 'Y'.
004800         10  NET-COMM-ELIGIBILITY-DATE.
004900             15  NET-COMM-ELIG-YYYY           PIC 9(04).
005000             15  NET-COMM-ELIG-MM             PIC 9(02).
005100             15  NET-COMM-ELIG-DD             PIC 9(02).
005101         10  NET-COMM-ELIGIBILITY-DATE-R      REDEFINES
005102             NET-COMM-ELIGIBILITY-DATE        PIC 9(08).
005110         10  TERMINATION-REASON               PIC X(02).
005120             88  SYSTEM-TERMINATED  VALUES 'M1' 'M2' 'ST'.
005130         10  SERVICE-FEE-IND                  PIC X.
005140             88  ELIGIBLE-FOR-SERVICE-FEES    VALUE 'Y'.
005150         10  EXPENSE-ALLOWANCE-IND            PIC X.
005160             88  ELIGIBLE-FOR-EXP-ALLOWANCES  VALUE 'Y'.
005200         10  REGION-NUMBER                    PIC X(05).
005210         10  WACC-INDICATOR                   PIC X(01).
005220         10  DART-EFFECTIVE-DATE.
005230             15  DART-EFF-YYYY                PIC 9(04).
005240             15  DART-EFF-MM                  PIC 9(02).
005250             15  DART-EFF-DD                  PIC 9(02).
005260         10  DART-EFFECTIVE-DATE-R            REDEFINES
005270             DART-EFFECTIVE-DATE              PIC 9(8).
005280         10  DART-TERMIN-DATE.
005290             15  DART-TERM-YYYY               PIC 9(04).
005291             15  DART-TERM-MM                 PIC 9(02).
005292             15  DART-TERM-DD                 PIC 9(02).
005293         10  DART-TERMIN-DATE-R               REDEFINES
005294             DART-TERMIN-DATE                 PIC 9(8).
005295         10  AGENT-TERM-STATUS                PIC X.
005296             88  VALID-AGENT-TERM-STATUS      VALUE 'N' 'S'.
005297         10  FICA-IND                         PIC X.
005298             88  VALID-FICA-IND               VALUE 'N' 'Y'.
005299         10  TRANSL-NUMBER                    PIC X(10).
005300         10  TIME-STAMP                       PIC X(26).          ENH1.5
005301         10  BROKER-DEALER-NUM                PIC X(5).           ENH669
005302         10  BD-BRANCH-NUM                    PIC X(9).           ENH669
005303         10  OSJ-IND                          PIC X(6).           ENH669
005304         10  OTHER-BD-CODE                    PIC X(9).           ENH669
005305         10  HOUSE-ACCOUNT                    PIC X.              ENH669
005306         10  TEMPLATE-IND                     PIC X.              ENH669
005307             88  TEMPLATE                     VALUE 'Y'.          ENH669
005308         10  TEMPLATE-SUP-ID                  PIC X(10).          ENH669
005309         10  TEMPLATE-SUP-PRO                 PIC X(3).           ENH669
005310         10  POSITION-TYPE-IND                PIC X(02).          ENH669
005311             88  COURTESY-CALC-ONLY          VALUE '01'.          ENH669
005312             88  BROKER-DEALER               VALUE '04'.          ENH669
005313         10  POSITION-TYPE-IND-NUM REDEFINES                      ENH669
005314             POSITION-TYPE-IND                PIC 9(02).          ENH669
005315         10  DIST-TABLE-ID                    PIC X(03).          ENH737
005316*        10  FILLER                           PIC X(66).          ENH1.5
005317*        10  FILLER                           PIC X(40).          ENH669
005318         10  REVERT-AGENT-ID                  PIC X(10).          ESM061
005319         10  REVERT-AGENT-PRO                 PIC X(03).          ESM061
005320         10  SERVICE-DATE.                                        ESM061
005321             15  SERVICE-DATE-YYYY            PIC 9(04).          ESM061
005322             15  SERVICE-DATE-MM              PIC 9(02).          ESM061
005323             15  SERVICE-DATE-DD              PIC 9(02).          ESM061
005324         10  SERVICE-DATE-R                   REDEFINES           ESM061
005325             SERVICE-DATE                     PIC 9(08).          ESM061
005326         10  INITIAL-CREATE-TIMESTAMP         PIC X(26).          ENH953
C55964         10  CAF-VESTING-CODE                 PIC X(02).
005327     05  PLAN-TABLE-OVERRIDE-DATA   OCCURS  20 TIMES.
005400         10  COVERAGE-PLAN-CODE               PIC X(06).
005500         10  PRODUCT-CODE                     PIC X(02).
005600         10  COMMISSION-RATE-OVERRIDE         PIC S9(3)V99 COMP-3.
005700         10  TABLE-ENTRY-OVERRIDE             PIC X(3).
005800         10  OVERRIDE-INDICATOR               PIC X.
005900             88  NO-OVERRIDE                  VALUE ' '.
006000             88  RATE-OVERRIDE                VALUE 'R'.
006100             88  TABLE-ENTRY-OVERRIDDEN       VALUE 'T'.
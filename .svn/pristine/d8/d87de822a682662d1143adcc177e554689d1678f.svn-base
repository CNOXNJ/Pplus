000100*& DOS 01
000200*01  ADVANCE-BALANCE-ADJUSTMENT-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800*================================================================*
001000     05  COMMON-DATA-AREA.
001100         10  RDW-LENGTH                        PIC S9(04) COMP.
001200         10  FILLER                            PIC  X(02).
001300         10  TRX-COMMON-AREA-KEY.
001400             15  COMPANY-CODE                  PIC  X(03).
001500             15  POLICY-NUMBER                 PIC  X(15).
001600             15  AGENT-ID                      PIC  X(10).
001700             15  AGENT-PROFILE                 PIC  X(03).
001800             15  TRX-CODE                      PIC  X(04).
001900                 88  ADVANCE-BALANCE-ADJUSTMENT-TRX  VALUE 'CPD '.
002000             15  EFFECTIVE-DATE.
002100                 20  EFFECTIVE-YYYY            PIC  9(04).
002200                 20  EFFECTIVE-MM              PIC  9(02).
002300                 20  EFFECTIVE-DD              PIC  9(02).
002400             15  ONLINE-DATE-TIME-STAMP.
002500                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
002600                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
002700             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
002800                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
002810                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
002900                 88  POLICY-LEVEL              VALUE 'P'.
003000             15  FILLER                        PIC  X(10).
003100         10  HEADER-INFO.
003200             15  ORIGINATOR-INFO.
003300                 20  OPER-ID                   PIC  X(04).
003400                 20  TERM-ID                   PIC  X(04).
003500                 20  ORIGINATOR-CODE           PIC  X(08).
003600             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003700                 88  DELETED-TRANSACTION       VALUE 'D'.
003800                 88  REVISED-TRANSACTION       VALUE 'R'.
003900             15  SORT-CLASS-CODE               PIC  9(01).
004000             15  SORT-SEQUENCE                 PIC  9(03).
004100             15  SORT-DATE.
004200                 20  SORT-YYYY                 PIC  9(04).
004300                 20  SORT-MM                   PIC  9(02).
004400                 20  SORT-DD                   PIC  9(02).
004500             15  FILE-CODE                     PIC S9(5) COMP-3.
004600             15  PROCESS-DATE.
004700                 20  PROCESS-YYYY              PIC  9(04).
004800                 20  PROCESS-MM                PIC  9(02).
004900                 20  PROCESS-DD                PIC  9(02).
005000             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005100                 88  ONLINE-TRX                VALUE 'OL'.
005200             15  REVERSAL-CODE                 PIC X(01).
005300                 88  REVERSAL-TRX      VALUE 'R'.
005400             15  REVERSAL-DATE.
005500                 20  REVERSAL-YYYY             PIC  9(04).
005600                 20  REVERSAL-MM               PIC  9(02).
005700                 20  REVERSAL-DD               PIC  9(02).
005800             15  REVERSAL-FILE-CODE            PIC S9(5) COMP-3.
005900             15  SOURCE-OF-TRX-CODE            PIC  X.
006000                 88  INTERNAL-REVERSAL         VALUE '1'.
006100                 88  EXTERNAL-TRX              VALUE '2'.
006200                 88  INTERNAL-TRX              VALUE '3'.
006300                 88  REAPPLY-TRX               VALUE '4'.
006400             15  TRX-AMOUNT                   PIC S9(9)V99 COMP-3.
006500             15  ADMIN-SEQUENCE-NO             PIC S9(11) COMP-3.
006600             15  COVERAGE-SEQUENCE-NO          PIC XX.
006700             15  EXPLODE-INDICATOR             PIC X.
006800             15  PRODUCT-CODE                  PIC XX.
006900                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
007000                                                  'A4'.
007100                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
007200                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
007300                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
007400                 88  COMMISSION-PRODUCT     VALUE 'C1'.
007500             15  FILLER                        PIC X(5).
007600             15  CLIENT-CONTROL-NUMBER.
007700                 20 SYSTEM-DATE.
007800                    25  SYSTEM-YEAR            PIC 9(2).
007900                    25  SYSTEM-MONTH           PIC 9(2).
008000                    25  SYSTEM-DAY             PIC 9(2).
008100                 20 HOUR-AND-MINUTE            PIC 9(4).
008200                 20 INTERN-EXTERN-IND          PIC X.
008300                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
008400                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
008500                 20 BATCH-CODE                 PIC XX.
008600                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
008700                 20  SEQUENCE-NO               PIC 9(5).
008800             15  CLIENT-ID-NUMBER              PIC X(15).
008900             15  ADMN-POST-NUMBER              PIC X(12).
008910*            15  FILLER                        PIC X(55).
008920             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
008930                 20 ORIG-EFFECTIVE-DATE        PIC 9(08).          PP0810
008940                 20 RECORD-TYPE                PIC X(01).          PP0810
008950                 20 ACTION-IND                 PIC X(01).          PP0810
008960                 20 HISTORY-PROCESS-DATE       PIC 9(08).          PP0810
008970                 20 PPLUS-FUTURE-USE           PIC X(37).          PP0810
009000             15  ERROR-AREA.
009100                 20  ERROR-CODE                PIC  X(04)
009200                                               OCCURS 10 TIMES.
009210
009211
009212         10  FUND-NUMBER                       PIC X(03).
009213         10  FILLER                            PIC X(38).
009214
009215
009220     05  BROKER-DEALER-INFO.
009230         10  TRADE-PARTNER-ID-NUM              PIC X(20).
009240         10  CLEARINGHOUSE-NAME                PIC X(30).
009250         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
009260         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
009270         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
009280         10  DISTRIB-TRX-ID-NUM                PIC X(30).
009290         10  APPLICATION-CTL-NUM               PIC X(20).
009291         10  FILLER-FUTURE-USE                 PIC X(68).
009300     05  TRANSACTION-INFORMATION.
009400         10  ADVANCE-FILE-IMAGE-BEFORE-TRX.
009500           15  ADVANCE-KEY.
009600               20  COMPANY-CODE                 PIC X(3).
009700               20  POLICY-NUMBER                PIC X(15).
009800               20  PRODUCER-GROUP-CODE          PIC X(02).
009900               20  LEVEL1-AGENT-ROLE-CODE       PIC X(02).
009910               20  LEVEL1-AGENT-NUMBER.
009920                   25  LEVEL1-AGENT-ID          PIC X(10).
009930                   25  LEVEL1-AGENT-PROFILE     PIC X(3).
010000               20  AGENT-NUMBER.
010100                   25  AGENT-ID                 PIC X(10).
010200                   25  AGENT-PROFILE            PIC X(03).
010300               20  COVERAGE-SEQUENCE-NO         PIC X(02).
010400               20  ADVANCE-EFFECTIVE-DATE       PIC 9(8).
010500           15  ADVANCE-INFO.
010600               20  INITIAL-ADVANCE-AMOUNT       PIC S9(9)V99
010700                                                COMP-3.
010800               20  OFFSET-RECOUP-TOTAL          PIC S9(9)V99
010900                                                COMP-3.
011000               20  SCHEDULED-RECOUPMENT-DATE    PIC 9(8).
011100               20  ADVANCE-TO-DATE.
011200                   25  ADVANCE-TO-YYYY          PIC X(04).
011300                   25  ADVANCE-TO-MM            PIC X(02).
011400                   25  ADVANCE-TO-DD            PIC X(02).
011500               20  USER-AREA-1                  PIC X(60).
011600
011700         10  PHR-ACCESS-AREA.
011800             15  PHR-HIERARCHY-LEVEL         PIC X(02).
011900             15  PHR-TERMINATION-DATE        PIC 9(08).
012000         10  TRX-ADJUST-AREA.
012100             15  TRX-ADJUSTMENT-AMOUNT       PIC S9(09)V99
012200                                             COMP-3.
012300             15  TRX-DEBIT-CREDIT            PIC X.
012400                 88 DEBIT-ADJUSTMENT         VALUE 'D'.
012500                 88 CREDIT-ADJUSTMENT        VALUE 'C'.
012600             15  TRX-ADVANCE-DATE-ADJUSTMENT.
012700                 20  TRX-ADVANCE-TO-YYYY     PIC 9(04).
012800                 20  TRX-ADVANCE-TO-MM       PIC 9(02).
012900                 20  TRX-ADVANCE-TO-DD       PIC 9(02).
013000             15  TRX-DESCRIPTION             PIC X(40).
013100             15  FILLER                      PIC X(30).
013200         10  TRX-SAVE-AREA.
013300             15  LAST-FIN-ACTIVITY-DATE      PIC X(08).
013400             15  LAST-NON-FIN-ACTIVITY-DATE  PIC X(08).
013500             15  FILLER                      PIC X(100).

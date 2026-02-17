000100*& DOS 01
000200*01  ABC-TRX-REC.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* V-B743   CT07996 2002  CHG OMNI-POST-NUMBER FROM 15 TO 12 BYTES*V-B743
000900* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
001000*                      MID-TIER FUNCTIONALITY                    * REL2.4
001100* ESM067 Z001726 10/05 TRAILS                                    * ESM067
      * MOD006   WGM  11/04  CONSECO - ADD ORIG-PROCESS-DATE           * MOD006
001200*================================================================*
001300     05  COMMON-DATA-AREA.
001400         10  RDW-LENGTH                        PIC S9(04) COMP.
001500         10  FILLER                            PIC  X(02).
001600         10  TRX-COMMON-AREA-KEY.
001700             15  COMPANY-CODE                  PIC  X(03).
001800             15  POLICY-NUMBER                 PIC  X(15).
001900             15  AGENT-ID                      PIC  X(10).
002000             15  AGENT-PROFILE                 PIC  X(03).
002100             15  TRX-CODE                      PIC  X(04).
002200                 88  ASSET-BASED-COMM-EXTRACT        VALUE 'ABC '.
002300             15  EFFECTIVE-DATE.
002400                 20  EFFECTIVE-YYYY            PIC  9(04).
002500                 20  EFFECTIVE-MM              PIC  9(02).
002600                 20  EFFECTIVE-DD              PIC  9(02).
002700             15  EFFECTIVE-DATE-R REDEFINES
002800                 EFFECTIVE-DATE                PIC 9(08).
002900             15  ONLINE-DATE-TIME-STAMP.
003000                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003100                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003200             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
003300                 88  CLIENT-LEVEL              VALUE 'C'.
003400                 88  POLICY-LEVEL              VALUE 'P'.
003500             15  FILLER                        PIC  X(10).
003600         10  HEADER-INFO.
003700             15  ORIGINATOR-INFO.
003800                 20  OPER-ID                   PIC  X(04).
003900                 20  TERM-ID                   PIC  X(04).
004000                 20  ORIGINATOR-CODE           PIC  X(08).
004100             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
004200                 88  DELETED-TRANSACTION       VALUE 'D'.
004300                 88  REVISED-TRANSACTION       VALUE 'R'.
004400             15  SORT-CLASS-CODE               PIC  9(01).
004500             15  SORT-SEQUENCE                 PIC  9(03).
004600             15  SORT-DATE.
004700                 20  SORT-YYYY                 PIC  9(04).
004800                 20  SORT-MM                   PIC  9(02).
004900                 20  SORT-DD                   PIC  9(02).
005000             15  FILE-CODE-X.
005100                 20  FILE-CODE                 PIC S9(5) COMP-3.
005200             15  PROCESS-DATE.
005300                 20  PROCESS-YYYY              PIC  9(04).
005400                 20  PROCESS-MM                PIC  9(02).
005500                 20  PROCESS-DD                PIC  9(02).
005600             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005700                 88  ONLINE-TRX                VALUE 'OL'.
005800                 88  VANTAGE-ONE               VALUE 'V1'.
005900                 88  UNIVERSAL-LIFE            VALUE 'UL'.
006000             15  REVERSAL-CODE                 PIC X(01).
006100                 88  REVERSAL-TRX      VALUE 'R'.
006200             15  REVERSAL-DATE.
006300                 20  REVERSAL-YYYY             PIC  9(04).
006400                 20  REVERSAL-MM               PIC  9(02).
006500                 20  REVERSAL-DD               PIC  9(02).
006600             15  REVERSAL-FILE-CODE-X.
006700                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
006800             15  SOURCE-OF-TRX-CODE            PIC  X.
006900                 88  INTERNAL-REVERSAL         VALUE '1'.
007000                 88  EXTERNAL-TRX              VALUE '2'.
007100                 88  INTERNAL-TRX              VALUE '3'.
007200                 88  REAPPLY-TRX               VALUE '4'.
007300             15  TRX-AMOUNT-X.
007400                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
007500             15  ADMIN-SEQUENCE-NO-X.
007600                 20  ADMIN-SEQUENCE-NO         PIC S9(11)  COMP-3.
007700             15  COVERAGE-SEQUENCE-NO          PIC XX.
007800             15  EXPLODE-INDICATOR             PIC X.
007900             15  PRODUCT-CODE                  PIC XX.
008000                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
008100                                                  'A4'.
008200                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
008300                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
008400                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
008500                 88  COMMISSION-PRODUCT     VALUE 'C1'.
008600             15  FILLER                        PIC X(5).
008700             15  CLIENT-CONTROL-NUMBER.
008800                 20 SYSTEM-DATE.
008900                    25  SYSTEM-YEAR            PIC 9(2).
009000                    25  SYSTEM-MONTH           PIC 9(2).
009100                    25  SYSTEM-DAY             PIC 9(2).
009200                 20 HOUR-AND-MINUTE            PIC 9(4).
009300                 20 INTERN-EXTERN-IND          PIC X.
009400                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
009500                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
009600                 20 BATCH-CODE                 PIC XX.
009700                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
009800                 20  SEQUENCE-NO               PIC 9(5).
009900             15  CLIENT-ID-NUMBER              PIC X(15).
010000*            15  OMNI-POST-NUMBER              PIC X(15).         V-B743
010100             15  OMNI-POST-NUMBER              PIC X(12).
      ****** MOD006 ****** 11/05/04 ******* START ****** WMCCABE *******       
010200*            15  FILLER                        PIC X(55).          MOD006
                   15  PPLUS-TRX-COMMON-FETCH-DATA.                      MOD006
                       20  ORIG-EFFECTIVE-DATE      PIC 9(08).           MOD006
                       20  RECORD-TYPE              PIC X(01).           MOD006
                       20  ACTION-IND               PIC X(01).           MOD006
                       20  HISTORY-PROCESS-DATE     PIC 9(08).           MOD006
                       20  ORIG-PROCESS-DATE        PIC 9(08).           MOD006
                       20  ORIG-PROCESS-DATE-X      REDEFINES            MOD006
                           ORIG-PROCESS-DATE        PIC X(08).           MOD006
                       20  PPLUS-FUTURE-USE         PIC X(29).           MOD006
      ****** MOD006 ****** 11/05/04 *******  END  ****** WMCCABE *******       
010300             15  ERROR-AREA.
010400                 20  ERROR-CODE                PIC  X(04)
010500                                               OCCURS 10 TIMES.
010600         10  FUND-NUMBER                   PIC X(03).
010700         10  FILLER                        PIC X(38).
010800     05  BROKER-DEALER-INFO.
010900         10  TRADE-PARTNER-ID-NUM          PIC X(20).
011000         10  CLEARINGHOUSE-NAME            PIC X(30).
011100         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
011200         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
011300         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
011400         10  DISTRIB-TRX-ID-NUM            PIC X(30).
011500         10  APPLICATION-CTL-NUM           PIC X(20).
011600         10  FILLER-FUTURE-USE             PIC X(68).
011700     05  TRANSACTION-INFORMATION.
011800         10  PRIOR-ACCOUNT-VALUE-X.
011900             15  PRIOR-ACCOUNT-VALUE  PIC S9(09)V99 COMP-3.
012000         10  CURRENT-ACCOUNT-VALUE-X.
012100             15  CURRENT-ACCOUNT-VALUE
012200                                      PIC S9(09)V99 COMP-3.
012300         10  TOTAL-POLICY-COMMISSIONS-X.
012400             15  TOTAL-POLICY-COMMISSIONS
012500                                      PIC S9(09)V99 COMP-3.
012600         10  STATUTORY-COMPANY-CODE   PIC X(3).
012700         10  PLAN-CODE                PIC X(6).
012800         10  LINE-OF-BUSINESS-CODE    PIC X(3).
012900         10  LAST-FIN-ACTIVITY-DATE   PIC X(8).
013000         10  ABC-VALUATION-METHOD     PIC X(1).
013100         10  ABC-VALUATION-FREQUENCY  PIC 9(2).
013200         10  LAST-VALUATION-DATE      PIC 9(8).
013300         10  NEXT-VALUATION-DATE      PIC 9(8).
013400         10  WAITING-PERIOD           PIC 9(3).
013500         10  MINIMUM-ASSET-VALUE      PIC S9(11)V99.
013600         10  COMMISSION-INDICATOR     PIC X(1).                    ESM067
013700             88  COMMISSION-NOT-ALLOWED                            ESM067
013800                                      VALUE 'N'.                   ESM067
013900         10  FILLER                   PIC X(553).                  ESM067
014000*        10  FILLER                   PIC X(554).                  ESM067

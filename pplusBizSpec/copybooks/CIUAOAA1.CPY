000100*& DOS 01
000200*01  ADVANCE-COMMISSIONS-TRX.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910* NBA137 CT07962 12/06 AGENT ADVANCE MODIFICATION                * NBA137
000920* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000930*                      USED AT THE FRONT END                     * PP0810
      * V-E475 CT07962 11/08 ADDED LAST FINANCIAL ACTIVITY DATE        * V-E475
001000*================================================================*
001300     05  RDW-LENGTH                        PIC S9(04) COMP.
001400     05  FILLER                            PIC  X(02).
001500     05  TRX-COMMON-AREA-KEY.
001600         10  COMPANY-CODE                  PIC  X(03).
001700         10  POLICY-NUMBER                 PIC  X(15).
002100         10  AGENT-ID                      PIC  X(10).
002200         10  AGENT-PROFILE                 PIC  X(03).
002300         10  TRX-CODE                      PIC  X(04).
002400             88  ADVANCE-ANNUALIZED-COMMS  VALUE 'AA  ' 'NAA'.
002409             88  FIRST-PREMIUM-ADVANCE-TRX VALUE 'FA  '.
002410             88  ISSUE-ADVANCE-TRX         VALUE 'AA  '.
002420             88  SUBMIT-ADVANCE-TRX        VALUE 'NAA '.
002500         10  EFFECTIVE-DATE.
002600             15  EFFECTIVE-YYYY            PIC  9(04).
002700             15  EFFECTIVE-MM              PIC  9(02).
002800             15  EFFECTIVE-DD              PIC  9(02).
002900         10  ONLINE-DATE-TIME-STAMP.
003000             15  DATE-PROCESSED            PIC  9(07) COMP-3.
003100             15  TIME-PROCESSED            PIC  9(07) COMP-3.
003200         10  GROUP-PROCESS-INDICATOR       PIC  X(01).
003210             88  CLIENT-LEVEL              VALUE 'C' 'G'.
003211             88  GROUP-PLAN-LEVEL          VALUE 'G'.
003220             88  POLICY-LEVEL              VALUE 'P'.
003230         10  FILLER                        PIC  X(10).
003300     05  HEADER-INFO.
003400         10  ORIGINATOR-INFO.
003500             15  OPER-ID                   PIC  X(04).
003600             15  TERM-ID                   PIC  X(04).
003700             15  ORIGINATOR-CODE           PIC  X(08).
003800         10  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003900             88  DELETED-TRANSACTION       VALUE 'D'.
004000             88  REVISED-TRANSACTION       VALUE 'R'.
004100         10  SORT-CLASS-CODE               PIC  9(01).
004200         10  SORT-SEQUENCE                 PIC  9(03).
004300         10  SORT-DATE.
004400             15  SORT-YYYY                 PIC  9(04).
004500             15  SORT-MM                   PIC  9(02).
004600             15  SORT-DD                   PIC  9(02).
004700         10  FILE-CODE-X.
004710             15  FILE-CODE                 PIC S9(5) COMP-3.
004800         10  PROCESS-DATE.
004900             15  PROCESS-YYYY              PIC  9(04).
005000             15  PROCESS-MM                PIC  9(02).
005100             15  PROCESS-DD                PIC  9(02).
005200         10  SYSTEM-SOURCE-CODE            PIC  X(02).
005300             88  ONLINE-TRX                VALUE 'OL'.
005400             88  VANTAGE-ONE               VALUE 'V1'.
005500             88  UNIVERSAL-LIFE            VALUE 'UL'.
005600         10  REVERSAL-CODE                 PIC X(01).
005700             88  REVERSAL-TRX              VALUE 'R'.
005710         10  REVERSAL-DATE.
005720             15  REVERSAL-YYYY             PIC  9(04).
005730             15  REVERSAL-MM               PIC  9(02).
005740             15  REVERSAL-DD               PIC  9(02).
005750         10  REVERSAL-FILE-CODE-X.
005760             15  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
005800         10  SOURCE-OF-TRX-CODE            PIC  X.
005900             88  INTERNAL-REVERSAL         VALUE '1'.
006000             88  EXTERNAL-TRX              VALUE '2'.
006100             88  INTERNAL-TRX              VALUE '3'.
006200             88  REAPPLY-TRX               VALUE '4'.
006210         10  TRX-AMOUNT-X.
006211             15  TRX-AMOUNT                PIC S9(9)V99 COMP-3.
006220         10  ADMIN-SEQUENCE-NO-X.
006221             15  ADMIN-SEQUENCE-NO         PIC S9(11)   COMP-3.
006230         10  COVERAGE-SEQUENCE-NO          PIC XX.
006240         10  EXPLODE-INDICATOR             PIC X.
006250         10  PRODUCT-CODE                  PIC XX.
006260             88  ANNUITY-PRODUCT           VALUE 'A1' 'A2' 'A3'
006270                                                  'A4'.
006280             88  ISWL-PRODUCT              VALUE 'I1' 'I2'.
006290             88  TRAD-PRODUCT              VALUE 'T1' 'T2'.
006300             88  UL-PRODUCT                VALUE 'U1' 'U2'.
006301             88  COMMISSION-PRODUCT        VALUE 'C1'.
006310         10  FILLER                        PIC X(5).
006320         10  CLIENT-CONTROL-NUMBER.
006330             15  SYSTEM-DATE.
006340                 20  SYSTEM-YEAR           PIC 9(2).
006350                 20  SYSTEM-MONTH          PIC 9(2).
006360                 20  SYSTEM-DAY            PIC 9(2).
006370             15  HOUR-AND-MINUTE           PIC 9(4).
006380             15  INTERN-EXTERN-IND         PIC X.
006390                 88  EXTERNAL-EXPL-TRX     VALUE 'E'.
006391                 88  INTERNAL-EXPL-TRX     VALUE 'I'.
006392             15  BATCH-CODE                PIC XX.
006393                 88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
006394             15  SEQUENCE-NO               PIC 9(5).
006395         10  CLIENT-ID-NUMBER              PIC X(15).
006396         10  ADMN-POST-NUMBER              PIC X(12).
006397*        10  FILLER                        PIC X(55).              PP0810
006398         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
006399             15 ORIG-EFFECTIVE-DATE        PIC 9(08).              PP0810
006400             15 RECORD-TYPE                PIC X(01).              PP0810
006401             15 ACTION-IND                 PIC X(01).              PP0810
006402             15 HISTORY-PROCESS-DATE       PIC 9(08).              PP0810
006403             15 PPLUS-FUTURE-USE           PIC X(37).              PP0810
006410         10  ERROR-AREA.
006500             15  ERROR-CODE                PIC  X(04)
006600                                           OCCURS 10 TIMES.
006610
006611
006612         10  FUND-NUMBER                   PIC X(03).
006613         10  FILLER                        PIC X(38).
006614
006615
006620     05  BROKER-DEALER-INFO.
006630         10  TRADE-PARTNER-ID-NUM          PIC X(20).
006640         10  CLEARINGHOUSE-NAME            PIC X(30).
006650         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
006660         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
006670         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
006680         10  DISTRIB-TRX-ID-NUM            PIC X(30).
006690         10  APPLICATION-CTL-NUM           PIC X(20).
006691         10  FILLER-FUTURE-USE             PIC X(68).
006700     05  TRANSACTION-INFORMATION.
006800         10  GENERATING-TRX-CODE           PIC  X(04).
006900             88  POLICY-SUBMIT                  VALUE 'NEA'.
007000             88  POLICY-ISSUE                   VALUE 'EA'
007001                                                      'RPEA'.
007002             88  POLICY-COMPLETION              VALUE 'PRC'.
007010             88  COVERAGE-ADD                   VALUE 'GS'.
007020             88  COVERAGE-SUBMIT                VALUE 'NGS'.
007100             88  BILLING-CHANGE                 VALUE 'LBI'.
007200             88  TERMINATING-TRX                VALUE 'PA' 'QA'
007201                                                      'TA'.
007210             88  REGULAR-EMINENT                VALUE 'NA'.
007220             88  DUMP-IN-EMINENT                VALUE 'MA'.
007230             88  INITIAL-PREMIUM                VALUE 'NA' 'MA'.
007400         10  BILL-OPTION-CODE              PIC  X(01).
007500         10  PREMIUM-BASIS-FOR-ADVANCE-X.
007510             15  PREMIUM-BASIS-FOR-ADVANCE PIC  S9(09)V99 COMP-3.
007600         10  TOTAL-POLICY-ADVANCES-X.
007610             15  TOTAL-POLICY-ADVANCES     PIC  S9(09)V99 COMP-3.
007700         10  TOTAL-POLICY-RECOUPMENTS-X.
007800             15  TOTAL-POLICY-RECOUPMENTS  PIC  S9(09)V99 COMP-3.
008300         10  COVERAGE-QUALIFIER            PIC  X(40).
008301         10  COVERAGE-QUALIFIER-R REDEFINES                        NBA137
008302             COVERAGE-QUALIFIER.                                   NBA137
008303             15  FILLER                    PIC X(39).              NBA137
008304             15  CQ-FORMAT-METHOD          PIC X(01).              NBA137
008310         10  TARGET-BASIS-FOR-ADVANCE-X.
008311             15  TARGET-BASIS-FOR-ADVANCE  PIC  S9(09)V99 COMP-3.
008320         10  MIP-BASIS-FOR-ADVANCE-X.
008321             15  MIP-BASIS-FOR-ADVANCE     PIC  S9(09)V99 COMP-3.
008330         10  ADVANCE-BASIS-X.
008340             15  ADVANCE-BASIS             PIC  S9(09)V99 COMP-3.
008400*        10  FILLER                        PIC  X(36).             NBA137
008500         10  CVG-TYPE                      PIC  X(02).             NBA137
008600         10  CVG-EFF-DTE                   PIC  X(08).             NBA137
008700         10  CVG-APP-SIGN-DTE              PIC  X(08).             NBA137
008800         10  CVG-PLAN-CODE                 PIC  X(06).             NBA137
008900         10  CVG-PIECE                     PIC  X(01).             NBA137
009000*        10  FILLER                        PIC  X(11).             NBA137
               10  LAST-FIN-ACTIVITY-DATE.                               V-E475
                   15  LAST-FIN-ACTIVITY-YYYY    PIC  X(04).             V-E475
                   15  LAST-FIN-ACTIVITY-MM      PIC  X(02).             V-E475
                   15  LAST-FIN-ACTIVITY-DD      PIC  X(02).             V-E475
               10  FILLER                        PIC  X(03).             V-E475
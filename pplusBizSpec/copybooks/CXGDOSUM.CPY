000100*& DOS 01
000200*01  AGENT-SUMMARY-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000000* ENH964   7962  2009  AGENT PORTAL                              *
001200*=================================================================
001900     03  AGENT-SUMMARY-DATA.
002000         05  COMPANY-CODE                PIC X(3).
002100         05  AGENT-ID                    PIC X(10).
000000         05  FINANCIAL-AMOUNTS           OCCURS 9 TIMES.
000000             10  FINANCIAL-AMOUNT-TYPE   PIC X(10).
000000                 88  YTD-EARNINGS        VALUE '1000500019'.
000000                 88  PRIOR-YEAR-EARNINGS VALUE '1000500020'.
000000                 88  PRIMARY-ACCOUNT-BALANCE
000000                                         VALUE '1000500021'.
000000                 88  PENDING-ADJUSTMENTS VALUE '1000500022'.
000000                 88  PENDING-PAY-BALANCE VALUE '1000500023'.
000000                 88  DEFERRED-ACCOUNT-BALANCE
000000                                         VALUE '1000500024'.
000000                 88  OUTSTANDING-ADVANCE-BALANCE
000000                                         VALUE '1000500025'.
000000                 88  DEFICIT-ACCOUNT-1-BALANCE
000000                                         VALUE '1000500026'.
000000                 88  DEFICIT-ACCOUNT-2-BALANCE
000000                                         VALUE '1000500027'.
000000             10  FINANCIAL-AMOUNT        PIC S9(13)V99 COMP-3.
000000         05  DEBIT-BALANCE-EFF-DATE.
000000             10  DEBIT-BALANCE-EFF-YYYY  PIC 9(4).
000000             10  DEBIT-BALANCE-EFF-MM    PIC 9(2).
000000             10  DEBIT-BALANCE-EFF-DD    PIC 9(2).
